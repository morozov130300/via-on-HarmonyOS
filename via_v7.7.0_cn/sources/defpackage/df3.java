package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.dialog.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class df3 extends ag2 {
    public r82 u0;
    public st1 v0;
    public tf1 w0 = null;

    public static /* synthetic */ void c3(df3 df3Var, a aVar, int i) {
        df3Var.u0.n2(i);
        df3Var.n3();
        aVar.p();
    }

    public static /* synthetic */ void f3(df3 df3Var, m5 m5Var, View view, int i, long j) {
        df3Var.u0.j(i + 1);
        df3Var.u0.u().L(true);
        df3Var.u0.N1(m5Var);
        df3Var.n3();
    }

    public static /* synthetic */ void g3(df3 df3Var, View view, int i, long j) {
        df3Var.u0.y0(i);
        df3Var.n3();
    }

    public static /* synthetic */ void h3(df3 df3Var, View view, int i, long j) {
        df3Var.u0.j(i);
        m5 m5VarU = df3Var.u0.u();
        boolean z = true;
        if (i != 2 && i != 1) {
            z = false;
        }
        if (m5VarU.t() && !z) {
            m5VarU.L(false);
            df3Var.u0.N1(m5VarU);
        }
        df3Var.n3();
    }

    private List j3() {
        ArrayList arrayList = new ArrayList();
        int iT0 = this.u0.t0();
        boolean z = (iT0 == 2 || iT0 == 1) && this.u0.u().t();
        int iB1 = this.u0.b1();
        arrayList.add(new ve3(iT0, z, iB1));
        arrayList.add(new jc3(1, U0(dc2.cf), e00.c(F(), db2.g, iT0)));
        arrayList.add(new jc3(2, U0(dc2.f0), e00.c(F(), db2.b, this.u0.k2())));
        arrayList.add(new u73(3, U0(dc2.o4), z));
        arrayList.add(new jc3(4, U0(dc2.Df), e00.c(F(), db2.i, iB1)));
        arrayList.add(new u73(5, U0(dc2.N1), U0(dc2.O1), this.u0.s2()));
        return arrayList;
    }

    public static List m3(Context context) {
        ex2 ex2Var = new ex2(context, df3.class, dc2.Qc, dc2.Fe);
        ex2Var.b(1, dc2.cf, new String[0]);
        ex2Var.a(2, dc2.f0, db2.b);
        ex2Var.b(3, dc2.o4, new String[0]);
        ex2Var.b(4, dc2.Df, new String[0]);
        ex2Var.b(5, dc2.N1, "变色", "上色");
        return ex2Var.f();
    }

    private void n3() {
        q3(j3());
    }

    private void q3(List list) {
        st1 st1Var = this.v0;
        if (st1Var == null) {
            return;
        }
        e.C0016e c0016eB = e.b(new we3(st1Var.H(), list));
        this.v0.M(list);
        c0016eB.c(this.v0);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.u0 = sg1.j();
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        this.v0 = new st1(Collections.EMPTY_LIST);
        lc3 lc3Var = new lc3();
        lc3Var.q(new gz1() { // from class: xe3
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.p3((jc3) obj, i);
            }
        });
        this.v0.L(jc3.class, lc3Var);
        w73 w73Var = new w73();
        w73Var.q(new gz1() { // from class: ye3
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.o3((u73) obj, i);
            }
        });
        this.v0.L(u73.class, w73Var);
        this.v0.L(ve3.class, new ff3());
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
        n3();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.Fe);
    }

    public final void i3() {
        a.m(F()).k0(dc2.cf).h0(db2.g, this.u0.t0(), new a.InterfaceC0033a() { // from class: af3
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                df3.h3(this.a, view, i, j);
            }
        }).m0();
    }

    public final void k3() {
        int iT0 = this.u0.t0();
        boolean z = true;
        if (iT0 != 2 && iT0 != 1) {
            z = false;
        }
        final m5 m5VarU = this.u0.u();
        boolean zT = m5VarU.t();
        boolean z2 = !zT;
        if (!zT && !z) {
            a.m(F()).k0(dc2.cf).O(dc2.j1).j0(new String[]{U0(dc2.ef), U0(dc2.df)}, -1, new a.InterfaceC0033a() { // from class: ze3
                @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                public final void a(View view, int i, long j) {
                    df3.f3(this.a, m5VarU, view, i, j);
                }
            }).m0();
            return;
        }
        m5VarU.L(z2);
        this.u0.N1(m5VarU);
        n3();
    }

    public final void l3() {
        tf1 tf1Var = this.w0;
        if (tf1Var == null) {
            tf1 tf1Var2 = new tf1(F());
            this.w0 = tf1Var2;
            int[] iArr = {mb2.I0, mb2.J0, mb2.K0};
            tf1Var2.setItemTextColor(xd3.u(F()));
            this.w0.setItemHighlightColor(xd3.m(F()));
            this.w0.setItemDrawableTint(xd3.o(F()));
            this.w0.setItemDrawaleHeight(sn3.f(F(), 90.0f));
            this.w0.setItemDrawableWidth(sn3.f(F(), 50.0f));
            this.w0.setItemTextSize(xd3.A(F()));
            this.w0.setItemBackground(s20.e(F(), mb2.c));
            this.w0.c(db2.b, iArr, this.u0.k2());
        } else {
            ((ViewGroup) tf1Var.getParent()).removeAllViews();
        }
        final a aVarB = a.m(F()).k0(dc2.f0).B(this.w0);
        aVarB.m0();
        this.w0.setHighlightChangedListener(new tf1.b() { // from class: cf3
            @Override // tf1.b
            public final void a(int i) {
                df3.c3(this.a, aVarB, i);
            }
        });
    }

    public final void o3(u73 u73Var, int i) {
        int iD = u73Var.d();
        if (iD == 3) {
            k3();
        } else if (iD == 5) {
            this.u0.S0(!u73Var.j());
            n3();
        }
    }

    public final void p3(jc3 jc3Var, int i) {
        int iD = jc3Var.d();
        if (iD == 1) {
            i3();
        } else if (iD == 2) {
            l3();
        } else if (iD == 4) {
            r3();
        }
    }

    public final void r3() {
        a.m(F()).k0(dc2.Df).h0(db2.i, this.u0.b1(), new a.InterfaceC0033a() { // from class: bf3
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                df3.g3(this.a, view, i, j);
            }
        }).m0();
    }
}
