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
public class ti1 extends ag2 {
    public ui1 u0;
    public st1 v0;

    public static /* synthetic */ void d3(ti1 ti1Var, boolean z, View view, a.d dVar) {
        ti1Var.getClass();
        ti1Var.u0.l(q03.f(dVar.c[0]), !z);
    }

    public static /* synthetic */ void e3(ti1 ti1Var, Boolean bool) {
        ti1Var.getClass();
        ti1Var.p3(ti1Var.l3(bool.booleanValue(), ti1Var.u0.n()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k3() {
        final boolean zP = this.u0.p();
        a.m(F()).k0(dc2.p).P(zP ? U0(dc2.p7) : U0(dc2.o7)).j("", "www.example.com", 1).d0(dc2.U8, new a.c() { // from class: si1
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                ti1.d3(this.a, zP, view, dVar);
            }
        }).V(dc2.U0, null).m0();
    }

    private List l3(boolean z, lz2 lz2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new u73(1, U0(dc2.n7), U0(z ? dc2.q7 : dc2.B0), z));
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

    /* JADX INFO: Access modifiers changed from: private */
    public void m3(final String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        a.m(F()).l0(q03.e(str)).j0(new String[]{U0(dc2.P), U0(dc2.w0)}, !this.u0.q(str) ? 1 : 0, new a.InterfaceC0033a() { // from class: oi1
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                this.a.u0.l(str, i == 0);
            }
        }).d0(dc2.U8, null).Z(dc2.d3, new View.OnClickListener() { // from class: pi1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.u0.s(str);
            }
        }).m0();
    }

    public static List n3(Context context) {
        ex2 ex2Var = new ex2(context, ti1.class, dc2.Qc, dc2.hd, dc2.n7);
        ex2Var.b(1, dc2.n7, new String[0]);
        ex2Var.b(2, dc2.p, new String[0]);
        return ex2Var.f();
    }

    private void o3() {
        this.u0.m().g(Y0(), new fx1() { // from class: qi1
            @Override // defpackage.fx1
            public final void a(Object obj) {
                ti1.e3(this.a, (Boolean) obj);
            }
        });
        this.u0.o().g(Y0(), new fx1() { // from class: ri1
            @Override // defpackage.fx1
            public final void a(Object obj) {
                ti1 ti1Var = this.a;
                ti1Var.p3(ti1Var.l3(ti1Var.u0.p(), (lz2) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p3(List list) {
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
        st1Var.L(m13.class, new o13(new a03() { // from class: li1
            @Override // defpackage.a03
            public final void a(Object obj) {
                this.a.m3((String) obj);
            }
        }));
        this.v0.L(jc3.class, new lc3(new gz1() { // from class: mi1
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.k3();
            }
        }));
        this.v0.L(l82.class, new m82());
        w73 w73Var = new w73();
        w73Var.q(new gz1() { // from class: ni1
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.u0.t(!((u73) obj).j());
            }
        });
        this.v0.L(u73.class, w73Var);
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
        o3();
        this.u0.r();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.n7));
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.u0 = (ui1) new k(this, sg1.n()).a(ui1.class);
    }
}
