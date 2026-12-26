package defpackage;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.dialog.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ba2 extends ag2 {
    public st1 u0;
    public ea2 v0;

    public static /* synthetic */ void c3(ba2 ba2Var, String str, View view) {
        ba2Var.v0.b().k(str);
        ba2Var.n3();
    }

    public static /* synthetic */ void d3(ba2 ba2Var, View view, int i, u73 u73Var) {
        ba2Var.getClass();
        if (u73Var.d() == 1) {
            ba2Var.o3(!u73Var.j());
        } else if (u73Var.d() == 2) {
            ba2Var.p3(!u73Var.j());
        }
    }

    public static /* synthetic */ void e3(ba2 ba2Var, View view, a.d dVar) {
        ba2Var.getClass();
        ba2Var.v0.b().a(dVar.c[0].trim());
        ba2Var.n3();
    }

    public static /* synthetic */ void f3(ba2 ba2Var, View view, int i, jc3 jc3Var) {
        ba2Var.getClass();
        if (jc3Var.d() == 4) {
            ba2Var.m3(jc3Var.e());
        } else if (jc3Var.d() == 3) {
            ba2Var.j3();
        } else {
            ba2Var.l3(jc3Var.a());
        }
    }

    public static /* synthetic */ void g3(ba2 ba2Var, View view, a.d dVar) {
        ba2Var.getClass();
        ba2Var.v0.b().m(dVar.c[0].trim());
        ba2Var.n3();
    }

    public static /* synthetic */ void h3(ba2 ba2Var, String str, View view, a.d dVar) {
        ba2Var.getClass();
        String strTrim = dVar.c[0].trim();
        ba2Var.v0.b().k(str);
        ba2Var.v0.b().a(strTrim);
        ba2Var.n3();
    }

    private void n3() {
        q3(k3(this.v0.b()));
    }

    private void q3(List list) {
        e.C0016e c0016eB = e.b(new k82(this.u0.H(), list));
        this.u0.M(list);
        c0016eB.c(this.u0);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void A1() {
        if (this.v0.b().g()) {
            l7.b(new Runnable() { // from class: u92
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.v0.b().b();
                }
            });
            boolean zF = this.v0.b().f();
            ea2 ea2Var = this.v0;
            if (zF) {
                ea2Var.f();
                this.v0.e();
            } else {
                ea2Var.f();
            }
        }
        super.A1();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        this.u0 = new st1(Collections.EMPTY_LIST);
        lc3 lc3Var = new lc3();
        lc3Var.q(new gz1() { // from class: v92
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                ba2.f3(this.a, view2, i, (jc3) obj);
            }
        });
        this.u0.L(jc3.class, lc3Var);
        this.u0.L(l82.class, new m82());
        w73 w73Var = new w73();
        w73Var.q(new gz1() { // from class: w92
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                ba2.d3(this.a, view2, i, (u73) obj);
            }
        });
        this.u0.L(u73.class, w73Var);
        this.t0.setAdapter(this.u0);
        SettingsSearchLocator.b(this, this.t0);
        n3();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, "Proxy");
    }

    public final void j3() {
        a.m(F()).l0(this.v0.b().h() ? "Add proxy rule" : "Add bypass rule").j("", "*example.com", 1).d0(dc2.U8, new a.c() { // from class: aa2
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                ba2.e3(this.a, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    public final List k3(fa2 fa2Var) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if (!ea2.c()) {
            arrayList.add(new jc3(0, "Enable Proxy", "Proxy is not supported.", true));
            return arrayList;
        }
        arrayList.add(new u73(1, "Enable proxy", (String) null, fa2Var.f()));
        arrayList.add(new jc3(4, "Proxy url", fa2Var.d()));
        arrayList.add(new u73(2, "Reverse bypass rules", (String) null, fa2Var.h(), !ea2.d()));
        arrayList.add(new jc3(3, mb2.l, fa2Var.h() ? "Add proxy rule" : "Add bypass rule"));
        Set setC = fa2Var.c();
        if (setC != null && !setC.isEmpty()) {
            if (fa2Var.h()) {
                arrayList.add(new l82("Proxy rules"));
            } else {
                arrayList.add(new l82("Bypass rules"));
            }
            ArrayList arrayList2 = new ArrayList(setC);
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                String str = (String) obj;
                arrayList.add(new jc3(str.hashCode() | Integer.MIN_VALUE, str));
            }
        }
        return arrayList;
    }

    public final void l3(final String str) {
        a.m(F()).l0(this.v0.b().h() ? "Edit proxy rule" : "Edit bypass rule").j(str, "*example.com", 1).d0(dc2.U8, new a.c() { // from class: y92
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                ba2.h3(this.a, str, view, dVar);
            }
        }).V(dc2.U0, null).Z(dc2.d3, new View.OnClickListener() { // from class: z92
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ba2.c3(this.a, str, view);
            }
        }).m0();
    }

    public final void m3(String str) {
        a.m(F()).l0("Proxy url").j(str, "socks://127.0.0.1:1080", 1).d0(dc2.U8, new a.c() { // from class: x92
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                ba2.g3(this.a, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    public final void o3(boolean z) {
        this.v0.b().l(z);
        n3();
    }

    public final void p3(boolean z) {
        this.v0.b().n(z);
        n3();
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        sg1.b(F()).m(this);
    }
}
