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
public class r30 extends ag2 {
    public r82 u0;
    public k60 v0;
    public st1 w0;
    public final Map x0 = new HashMap();
    public String y0 = null;

    public static /* synthetic */ void d3(r30 r30Var, String[] strArr, View view, int i, long j) {
        r30Var.getClass();
        FragmentUtils.k(r30Var, as0.class, as0.v3(strArr[i]), null);
    }

    public static /* synthetic */ void e3(r30 r30Var, String str, Boolean bool) {
        if (str.equals(r30Var.y0)) {
            r30Var.q3(null);
        } else {
            r30Var.p3();
        }
    }

    public static /* synthetic */ boolean f3(final r30 r30Var, View view, int i, wx wxVar) {
        r30Var.getClass();
        if (i == 0) {
            return false;
        }
        final String str = (String) r30Var.x0.get(Integer.valueOf(wxVar.d()));
        a.m(r30Var.F()).I(Arrays.asList(new ds1(0, r30Var.U0(dc2.c4), mb2.W), new ds1(1, r30Var.U0(dc2.d3), mb2.N, true)), new a.InterfaceC0033a() { // from class: m30
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i2, long j) {
                r30.g3(this.a, str, view2, i2, j);
            }
        }).p0(view);
        return true;
    }

    public static /* synthetic */ void g3(r30 r30Var, String str, View view, int i, long j) {
        if (i == 0) {
            r30Var.o3(str);
        } else {
            r30Var.n3(str);
        }
    }

    public static /* synthetic */ void i3(r30 r30Var, String str, Bundle bundle) {
        r30Var.getClass();
        if (bundle.getString("id") != null) {
            r30Var.p3();
        }
        r30Var.I0().x("result");
    }

    public static /* synthetic */ void j3(r30 r30Var, List list) {
        r30Var.y0 = r30Var.u0.j0();
        r30Var.r3(r30Var.m3(list));
    }

    public static /* synthetic */ void k3(r30 r30Var, View view, int i, wx wxVar) {
        r30Var.getClass();
        r30Var.q3((String) r30Var.x0.get(Integer.valueOf(wxVar.d())));
    }

    private List m3(List list) {
        ArrayList arrayList = new ArrayList();
        this.x0.clear();
        Iterator it = list.iterator();
        boolean z = true;
        while (it.hasNext()) {
            g30 g30Var = (g30) it.next();
            int iHashCode = g30Var.d().hashCode();
            this.x0.put(Integer.valueOf(iHashCode), g30Var.d());
            boolean zEquals = g30Var.d().equals(this.y0);
            if (zEquals) {
                z = false;
            }
            arrayList.add(new wx(iHashCode, g30Var.g(), zEquals));
        }
        arrayList.add(0, new wx(0, U0(dc2.N8), z));
        if (z && this.y0 != null) {
            this.y0 = null;
        }
        return arrayList;
    }

    private void p3() {
        ((c03) nz2.k(new Callable() { // from class: n30
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.v0.q();
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: o30
            @Override // defpackage.l20
            public final void accept(Object obj) {
                r30.j3(this.c, (List) obj);
            }
        }, new qx2());
    }

    private void r3(List list) {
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
        this.w0 = new st1(Collections.EMPTY_LIST);
        yx yxVar = new yx();
        yxVar.q(new gz1() { // from class: h30
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                r30.k3(this.a, view2, i, (wx) obj);
            }
        });
        yxVar.r(new hz1() { // from class: i30
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return r30.f3(this.a, view2, i, (wx) obj);
            }
        });
        this.w0.L(wx.class, yxVar);
        this.t0.setAdapter(this.w0);
        p3();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.L);
        pe3Var.d(dc2.x8, mb2.l, new View.OnClickListener() { // from class: j30
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.o3(null);
            }
        });
    }

    public final void n3(final String str) {
        ((c03) nz2.k(new Callable() { // from class: p30
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(this.c.v0.m(str));
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: q30
            @Override // defpackage.l20
            public final void accept(Object obj) {
                r30.e3(this.c, str, (Boolean) obj);
            }
        }, new qx2());
    }

    public final void o3(String str) {
        I0().z1("result", this, new v51() { // from class: k30
            @Override // defpackage.v51
            public final void a(String str2, Bundle bundle) {
                r30.i3(this.a, str2, bundle);
            }
        });
        if (str != null) {
            FragmentUtils.k(this, as0.class, as0.v3(str), null);
            return;
        }
        final String[] strArrD = u70.d();
        if (strArrD.length == 0) {
            FragmentUtils.k(this, as0.class, as0.v3(null), null);
            return;
        }
        String[] strArr = new String[strArrD.length];
        for (int i = 0; i < strArrD.length; i++) {
            g30 g30VarC = u70.c(strArrD[i]);
            strArr[i] = g30VarC == null ? U0(dc2.A) : g30VarC.g();
        }
        a.m(F()).k0(dc2.x8).L(strArr, new a.InterfaceC0033a() { // from class: l30
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i2, long j) {
                r30.d3(this.a, strArrD, view, i2, j);
            }
        }).m0();
    }

    public final void q3(String str) {
        boolean zEquals;
        String str2 = this.y0;
        if (str == null) {
            zEquals = str2 == null || str2.isEmpty();
        } else {
            zEquals = str.equals(str2);
        }
        if (zEquals) {
            return;
        }
        this.u0.D0(str);
        p3();
    }
}
