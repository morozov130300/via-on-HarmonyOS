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
public class bp1 extends ag2 {
    public cp1 u0;
    public st1 v0;

    public static /* synthetic */ void f3(bp1 bp1Var, Integer num) {
        bp1Var.getClass();
        bp1Var.r3(bp1Var.l3(num.intValue(), bp1Var.u0.p()));
    }

    public static /* synthetic */ void j3(bp1 bp1Var, View view, a.d dVar) {
        int i;
        bp1Var.getClass();
        String strF = q03.f(dVar.c[0]);
        if (dVar.b) {
            i = 3;
        } else {
            i = bp1Var.u0.m() == 2 ? 1 : 2;
        }
        bp1Var.u0.l(strF, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k3() {
        a aVarV = a.m(F()).l0(U0(dc2.p)).P(U0(this.u0.m() != 2 ? dc2.K7 : dc2.J7)).j("", "www.example.com", 1).d0(dc2.U8, new a.c() { // from class: wo1
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                bp1.j3(this.a, view, dVar);
            }
        }).V(dc2.U0, null);
        if (this.u0.m() == 2) {
            aVarV.z(dc2.c0, false);
        }
        aVarV.m0();
    }

    private List l3(int i, w43 w43Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wx(1, U0(dc2.I7), i == 3 ? U0(dc2.L7) : U0(dc2.B0), i == 3));
        arrayList.add(new jc3(2, mb2.l, U0(dc2.p)));
        if (w43Var != null) {
            List listE = w43Var.e(2);
            if (!listE.isEmpty()) {
                arrayList.add(new l82(U0(dc2.B0)));
                Iterator it = listE.iterator();
                while (it.hasNext()) {
                    arrayList.add(new m13((String) it.next()));
                }
            }
            List listE2 = w43Var.e(3);
            List listE3 = w43Var.e(1);
            if (!listE2.isEmpty() || !listE3.isEmpty()) {
                arrayList.add(new l82(U0(this.u0.m() != 2 ? dc2.T : dc2.z4)));
                Iterator it2 = listE2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new m13((String) it2.next(), U0(dc2.c0)));
                }
                Iterator it3 = listE3.iterator();
                while (it3.hasNext()) {
                    arrayList.add(new m13((String) it3.next()));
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
        a.m(F()).l0(q03.e(str)).j0(new String[]{U0(dc2.P), U0(dc2.w0), U0(dc2.c0)}, q3(this.u0.o(str)), new a.InterfaceC0033a() { // from class: zo1
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                bp1 bp1Var = this.a;
                bp1Var.u0.l(str, bp1Var.p3(i));
            }
        }).d0(dc2.U8, null).Z(dc2.d3, new View.OnClickListener() { // from class: ap1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.u0.s(str);
            }
        }).m0();
    }

    public static List n3(Context context) {
        ex2 ex2Var = new ex2(context, bp1.class, dc2.Qc, dc2.hd, dc2.I7);
        ex2Var.b(1, dc2.I7, new String[0]);
        ex2Var.b(2, dc2.p, new String[0]);
        return ex2Var.f();
    }

    private void o3() {
        this.u0.n().g(Y0(), new fx1() { // from class: xo1
            @Override // defpackage.fx1
            public final void a(Object obj) {
                bp1.f3(this.a, (Integer) obj);
            }
        });
        this.u0.q().g(Y0(), new fx1() { // from class: yo1
            @Override // defpackage.fx1
            public final void a(Object obj) {
                bp1 bp1Var = this.a;
                bp1Var.r3(bp1Var.l3(bp1Var.u0.m(), (w43) obj));
            }
        });
    }

    private int p3(int i) {
        if (i == 2) {
            return 3;
        }
        return i == 1 ? 2 : 1;
    }

    private int q3(int i) {
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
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
        uu.T();
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        this.v0 = new st1(Collections.EMPTY_LIST);
        w73 w73Var = new w73();
        w73Var.q(new gz1() { // from class: to1
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.u0.t(((u73) obj).j() ? 2 : 3);
            }
        });
        this.v0.L(u73.class, w73Var);
        this.v0.L(m13.class, new o13(new a03() { // from class: uo1
            @Override // defpackage.a03
            public final void a(Object obj) {
                this.a.m3((String) obj);
            }
        }));
        this.v0.L(jc3.class, new lc3(new gz1() { // from class: vo1
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                this.a.k3();
            }
        }));
        this.v0.L(l82.class, new m82());
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
        o3();
        this.u0.r();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.I7));
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.u0 = (cp1) new k(this, sg1.n()).a(cp1.class);
    }
}
