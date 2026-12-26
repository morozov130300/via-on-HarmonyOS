package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.k;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class qk3 extends ag2 {
    public rk3 u0;
    public st1 v0;

    public static /* synthetic */ void c3(qk3 qk3Var, String str, View view, a.d dVar) {
        qk3Var.getClass();
        if (e00.e(dVar.c, 1)) {
            return;
        }
        String str2 = dVar.c[0];
        qk3Var.u0.l(str, rw2.l(-999, str2, str2));
    }

    public static /* synthetic */ void f3(qk3 qk3Var, View view, a.d dVar) {
        qk3Var.getClass();
        qk3Var.n3(q03.f(dVar.c[0]));
    }

    public static /* synthetic */ void g3(qk3 qk3Var, View view, int i, jc3 jc3Var) {
        qk3Var.getClass();
        if (jc3Var.d() == 2) {
            qk3Var.k3();
        } else {
            FragmentUtils.i(qk3Var, hk3.class);
        }
    }

    public static /* synthetic */ void i3(qk3 qk3Var, List list, String str, View view, int i, long j) {
        qk3Var.getClass();
        if (((rw2) list.get(i)).d() == -999) {
            qk3Var.m3(str);
        } else {
            qk3Var.u0.l(str, (rw2) list.get(i));
        }
    }

    private void k3() {
        a.m(F()).k0(dc2.p).O(dc2.x).j("", "www.example.com", 1).d0(dc2.U8, new a.c() { // from class: kk3
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                qk3.f3(this.a, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n3(final String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        rw2 rw2VarQ = this.u0.q(str);
        final ArrayList arrayList = new ArrayList();
        arrayList.addAll(tk3.b(F()));
        arrayList.addAll(this.u0.m());
        arrayList.add(rw2.l(-999, U0(dc2.A), null));
        int size = arrayList.size();
        String[] strArr = new String[size];
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = ((rw2) arrayList.get(i2)).g();
            if (rw2VarQ.d() == ((rw2) arrayList.get(i2)).d()) {
                i = i2;
            }
        }
        a.m(F()).l0(q03.e(str)).j0(strArr, i, new a.InterfaceC0033a() { // from class: lk3
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i3, long j) {
                qk3.i3(this.a, arrayList, str, view, i3, j);
            }
        }).d0(dc2.U8, null).Z(dc2.d3, new View.OnClickListener() { // from class: mk3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.u0.u(str);
            }
        }).m0();
    }

    public static List o3(Context context) {
        ex2 ex2Var = new ex2(context, qk3.class, dc2.Qc, dc2.hd, dc2.w);
        ex2Var.b(1, dc2.w, "UA", "user agent", "浏览器标识");
        ex2Var.b(2, dc2.p, new String[0]);
        return ex2Var.f();
    }

    private void p3() {
        this.u0.s().g(Y0(), new fx1() { // from class: nk3
            @Override // defpackage.fx1
            public final void a(Object obj) {
                qk3 qk3Var = this.a;
                qk3Var.r3(qk3Var.l3((rw2) obj, qk3Var.u0.o()));
            }
        });
        this.u0.p().g(Y0(), new fx1() { // from class: ok3
            @Override // defpackage.fx1
            public final void a(Object obj) {
                qk3 qk3Var = this.a;
                qk3Var.r3(qk3Var.l3(qk3Var.u0.n(), (List) obj));
            }
        });
    }

    private void q3() {
        this.u0.t(tk3.b(F()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r3(List list) {
        e.C0016e c0016eB = e.b(new k82(this.v0.H(), list));
        this.v0.M(list);
        c0016eB.c(this.v0);
    }

    @Override // androidx.fragment.app.Fragment
    public void D1(boolean z) {
        super.D1(z);
        if (z) {
            return;
        }
        q3();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        st1 st1Var = new st1(Collections.EMPTY_LIST);
        this.v0 = st1Var;
        st1Var.L(jc3.class, new lc3(new gz1() { // from class: ik3
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                qk3.g3(this.a, view2, i, (jc3) obj);
            }
        }));
        this.v0.L(m13.class, new o13(new a03() { // from class: jk3
            @Override // defpackage.a03
            public final void a(Object obj) {
                this.a.n3((String) obj);
            }
        }));
        this.v0.L(l82.class, new m82());
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
        p3();
        q3();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.w));
    }

    public final List l3(rw2 rw2Var, List list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jc3(1, U0(dc2.w), rw2Var == null ? null : rw2Var.g()));
        arrayList.add(new jc3(2, mb2.l, U0(dc2.p)));
        if (list != null && !list.isEmpty()) {
            arrayList.add(new l82(U0(dc2.z4)));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                s23 s23Var = (s23) it.next();
                arrayList.add(new m13(s23Var.h(), s23Var.f()));
            }
        }
        return arrayList;
    }

    public final void m3(final String str) {
        rw2 rw2VarR = this.u0.r(str, null);
        a.m(F()).k0(dc2.A).w(false).j(rw2VarR == null ? null : rw2VarR.a(), U0(dc2.w), 3).d0(dc2.U8, new a.c() { // from class: pk3
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                qk3.c3(this.a, str, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.u0 = (rk3) new k(this, sg1.n()).a(rk3.class);
    }
}
