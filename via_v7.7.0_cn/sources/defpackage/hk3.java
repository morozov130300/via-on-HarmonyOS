package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class hk3 extends ag2 {
    public st1 u0;
    public r82 w0;
    public lk x0;
    public int v0 = -999;
    public final List y0 = new ArrayList();

    public static /* synthetic */ void d3(hk3 hk3Var, View view, int i, wx wxVar) {
        if (hk3Var.p3(hk3Var.v0) == i) {
            return;
        }
        hk3Var.s3((rw2) hk3Var.y0.get(i));
        hk3Var.t3(hk3Var.l3());
    }

    public static /* synthetic */ void e3(hk3 hk3Var, List list, View view, int i, long j) {
        hk3Var.getClass();
        hk3Var.r3((rw2) list.get(i));
        hk3Var.t3(hk3Var.l3());
    }

    public static /* synthetic */ void g3(hk3 hk3Var, int i, int i2, View view, int i3, long j) {
        if (i3 == 0) {
            hk3Var.n3(i);
            return;
        }
        if (i == hk3Var.v0) {
            hk3Var.s3((rw2) hk3Var.y0.get(0));
        }
        hk3Var.x0.v().a(i);
        hk3Var.y0.remove(i2);
        hk3Var.t3(hk3Var.l3());
    }

    public static /* synthetic */ void h3(hk3 hk3Var, int i, int i2, rw2 rw2Var) {
        List list = hk3Var.y0;
        if (i < 0) {
            list.add(rw2Var);
            hk3Var.t3(hk3Var.l3());
            hk3Var.t0.y1(hk3Var.y0.size());
        } else {
            list.set(i, rw2Var);
            if (i2 == hk3Var.v0) {
                hk3Var.s3(rw2Var);
            }
            if (hk3Var.w0.Q() == i2) {
                hk3Var.r3(rw2Var);
            }
            hk3Var.t3(hk3Var.l3());
        }
    }

    public static /* synthetic */ boolean i3(final hk3 hk3Var, View view, final int i, wx wxVar) {
        final int iD = ((rw2) hk3Var.y0.get(i)).d();
        if (iD <= 0) {
            return true;
        }
        a.m(hk3Var.F()).I(Arrays.asList(new ds1(0, hk3Var.U0(dc2.c4), mb2.W), new ds1(1, hk3Var.U0(dc2.d3), mb2.N, true)), new a.InterfaceC0033a() { // from class: bk3
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i2, long j) {
                hk3.g3(this.a, iD, i, view2, i2, j);
            }
        }).p0(view);
        return true;
    }

    public static /* synthetic */ void j3(hk3 hk3Var, String str, Bundle bundle) {
        hk3Var.getClass();
        int i = bundle.getInt("ua_result", 0);
        if (i > 0) {
            hk3Var.u3(i);
        }
        hk3Var.I0().x("ua_result");
    }

    public static /* synthetic */ void k3(hk3 hk3Var, View view, int i, jc3 jc3Var) {
        hk3Var.getClass();
        if (jc3Var.d() == 1) {
            hk3Var.m3();
        }
    }

    private List l3() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.y0.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                arrayList.add(new l82(U0(dc2.Oc)));
                arrayList.add(new jc3(1, U0(dc2.Gf), tk3.d(F(), this.w0.Q())));
                return arrayList;
            }
            rw2 rw2Var = (rw2) it.next();
            int iD = rw2Var.d();
            String strG = rw2Var.g();
            if (rw2Var.d() != this.v0) {
                z = false;
            }
            arrayList.add(new wx(iD, strG, z));
        }
    }

    public static List o3(Context context) {
        ex2 ex2Var = new ex2(context, hk3.class, dc2.Qc, dc2.w);
        ex2Var.b(1, dc2.Gf, new String[0]);
        return ex2Var.f();
    }

    private int p3(int i) {
        int size = this.y0.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((rw2) this.y0.get(i2)).d() == i) {
                return i2;
            }
        }
        return -1;
    }

    private void q3() {
        List listB = tk3.b(F());
        this.v0 = this.w0.h0();
        listB.addAll(this.x0.v().c(1));
        this.y0.clear();
        this.y0.addAll(listB);
        this.u0.M(listB);
    }

    private void t3(List list) {
        st1 st1Var = this.u0;
        if (st1Var == null) {
            return;
        }
        e.C0016e c0016eB = e.b(new k82(st1Var.H(), list));
        this.u0.M(list);
        c0016eB.c(this.u0);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        st1 st1Var = new st1(Collections.EMPTY_LIST);
        this.u0 = st1Var;
        st1Var.L(l82.class, new m82());
        yx yxVar = new yx();
        yxVar.q(new gz1() { // from class: yj3
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                hk3.d3(this.a, view2, i, (wx) obj);
            }
        });
        yxVar.r(new hz1() { // from class: zj3
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return hk3.i3(this.a, view2, i, (wx) obj);
            }
        });
        this.u0.L(wx.class, yxVar);
        lc3 lc3Var = new lc3();
        lc3Var.q(new gz1() { // from class: ak3
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                hk3.k3(this.a, view2, i, (jc3) obj);
            }
        });
        this.u0.L(jc3.class, lc3Var);
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        this.t0.setAdapter(this.u0);
        SettingsSearchLocator.b(this, this.t0);
        this.w0 = sg1.j();
        this.x0 = sg1.f();
        q3();
        t3(l3());
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        qe3.a(pe3Var, dc2.w);
        pe3Var.d(dc2.x8, mb2.l, new View.OnClickListener() { // from class: dk3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.n3(0);
            }
        });
    }

    public final void m3() {
        final ArrayList arrayList = new ArrayList();
        int iQ = this.w0.Q();
        for (rw2 rw2Var : this.y0) {
            int iD = rw2Var.d();
            if (iD > 0) {
                arrayList.add(rw2Var);
            } else if (iD == 0 || tk3.f(iD)) {
                arrayList.add(rw2Var);
            }
        }
        String[] strArr = new String[arrayList.size()];
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = ((rw2) arrayList.get(i2)).g();
            if (((rw2) arrayList.get(i2)).d() == iQ) {
                i = i2;
            }
        }
        a.m(F()).l0(U0(dc2.Gf)).j0(strArr, i, new a.InterfaceC0033a() { // from class: ck3
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i3, long j) {
                hk3.e3(this.a, arrayList, view, i3, j);
            }
        }).m0();
        xh3.e().o(true);
    }

    public final void n3(int i) {
        I0().z1("ua_result", this, new v51() { // from class: ek3
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                hk3.j3(this.a, str, bundle);
            }
        });
        FragmentUtils.k(this, gv0.class, gv0.k3(i), null);
    }

    public final void r3(rw2 rw2Var) {
        this.w0.w2(rw2Var.d());
        if (this.w0.f2().l()) {
            xh3.e().o(true);
        }
    }

    public final void s3(rw2 rw2Var) {
        int iD = rw2Var.d();
        this.v0 = iD;
        this.w0.D(iD);
        xh3.e().o(true);
    }

    public final void u3(final int i) {
        if (this.u0 == null) {
            return;
        }
        final int iP3 = p3(i);
        ((as1) pr1.i(new Callable() { // from class: fk3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.x0.v().d(i);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.a(Y0()))).a(new l20() { // from class: gk3
            @Override // defpackage.l20
            public final void accept(Object obj) {
                hk3.h3(this.c, iP3, i, (rw2) obj);
            }
        }, new c73());
    }
}
