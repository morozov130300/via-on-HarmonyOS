package defpackage;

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
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class d70 extends ag2 {
    public r82 u0;
    public k60 v0;
    public st1 w0;
    public final Map x0 = new HashMap();

    public static /* synthetic */ void e3(d70 d70Var, String str, View view, int i, long j) {
        if (i == 0) {
            d70Var.o3(null, str);
        } else {
            d70Var.n3(str);
        }
    }

    public static /* synthetic */ void f3(d70 d70Var, List list) {
        d70Var.q3(d70Var.m3(list));
        d70Var.a3(list.isEmpty());
    }

    public static /* synthetic */ void h3(d70 d70Var, String str, Bundle bundle) {
        d70Var.getClass();
        if (bundle.getString("sug_result", null) != null) {
            d70Var.p3();
        }
        d70Var.I0().x("sug_result");
    }

    public static /* synthetic */ void j3(d70 d70Var, View view, int i, long j) {
        d70Var.getClass();
        FragmentUtils.k(d70Var, ls0.class, ls0.j3(i == 0 ? 1 : 2), null);
    }

    public static /* synthetic */ void k3(d70 d70Var, View view, int i, jc3 jc3Var) {
        d70Var.getClass();
        d70Var.o3(null, (String) d70Var.x0.get(Integer.valueOf(jc3Var.d())));
    }

    public static /* synthetic */ boolean l3(final d70 d70Var, View view, int i, jc3 jc3Var) {
        d70Var.getClass();
        final String str = (String) d70Var.x0.get(Integer.valueOf(jc3Var.d()));
        a.m(d70Var.F()).I(Arrays.asList(new ds1(0, d70Var.U0(dc2.c4), mb2.W), new ds1(1, d70Var.U0(dc2.d3), mb2.N, true)), new a.InterfaceC0033a() { // from class: y60
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i2, long j) {
                d70.e3(this.a, str, view2, i2, j);
            }
        }).p0(view);
        return true;
    }

    private List m3(List list) {
        ArrayList arrayList = new ArrayList();
        this.x0.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r60 r60Var = (r60) it.next();
            if (r60Var.g() == 1) {
                int iHashCode = r60Var.d().hashCode();
                this.x0.put(Integer.valueOf(iHashCode), r60Var.d());
                arrayList.add(new jc3(iHashCode, r60Var.e()));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(0, new l82(U0(dc2.ne)));
        }
        int size = arrayList.size();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            r60 r60Var2 = (r60) it2.next();
            if (r60Var2.g() == 2) {
                int iHashCode2 = r60Var2.d().hashCode();
                this.x0.put(Integer.valueOf(iHashCode2), r60Var2.d());
                arrayList.add(new jc3(iHashCode2, r60Var2.e()));
            }
        }
        if (arrayList.size() > size) {
            arrayList.add(size, new l82(U0(dc2.a8)));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p3() {
        ((c03) nz2.k(new Callable() { // from class: w60
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.v0.r();
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: x60
            @Override // defpackage.l20
            public final void accept(Object obj) {
                d70.f3(this.c, (List) obj);
            }
        }, new qx2());
    }

    private void q3(List list) {
        e.C0016e c0016eB = e.b(new k82(this.w0.H(), list));
        this.w0.M(list);
        c0016eB.c(this.w0);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.u0 = sg1.j();
        this.v0 = sg1.e();
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        ce3.e(this.t0);
        st1 st1Var = new st1(Collections.EMPTY_LIST);
        this.w0 = st1Var;
        st1Var.L(l82.class, new m82());
        lc3 lc3Var = new lc3();
        lc3Var.q(new gz1() { // from class: u60
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                d70.k3(this.a, view2, i, (jc3) obj);
            }
        });
        lc3Var.r(new hz1() { // from class: v60
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return d70.l3(this.a, view2, i, (jc3) obj);
            }
        });
        this.w0.L(jc3.class, lc3Var);
        this.t0.setAdapter(this.w0);
        p3();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.K));
        pe3Var.d(dc2.x8, mb2.l, new View.OnClickListener() { // from class: t60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.o3(view, null);
            }
        });
    }

    public final void n3(final String str) {
        ((c03) nz2.k(new Callable() { // from class: b70
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(this.c.v0.v(str));
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: c70
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.p3();
            }
        }, new qx2());
    }

    public final void o3(View view, String str) {
        I0().z1("sug_result", this, new v51() { // from class: z60
            @Override // defpackage.v51
            public final void a(String str2, Bundle bundle) {
                d70.h3(this.a, str2, bundle);
            }
        });
        if (str == null) {
            a.m(F()).L(new String[]{U0(dc2.ne), U0(dc2.a8)}, new a.InterfaceC0033a() { // from class: a70
                @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
                public final void a(View view2, int i, long j) {
                    d70.j3(this.a, view2, i, j);
                }
            }).r0(view);
        } else {
            FragmentUtils.k(this, ls0.class, ls0.k3(str), null);
        }
    }
}
