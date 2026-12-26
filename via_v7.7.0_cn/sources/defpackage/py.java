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
public class py extends ag2 {
    public qy u0;
    public st1 v0;

    public static /* synthetic */ void d3(py pyVar, Integer num) {
        pyVar.getClass();
        pyVar.s3(pyVar.l3(num.intValue(), pyVar.u0.p()));
    }

    public static /* synthetic */ void e3(py pyVar, View view, a.d dVar) {
        int i;
        pyVar.getClass();
        String strF = q03.f(dVar.c[0]);
        if (dVar.b) {
            i = 3;
        } else {
            i = pyVar.u0.o() == 2 ? 1 : 2;
        }
        pyVar.u0.l(strF, i);
    }

    public static /* synthetic */ void f3(py pyVar, View view, int i, jc3 jc3Var) {
        pyVar.getClass();
        if (jc3Var.d() == 2) {
            pyVar.k3();
        } else {
            pyVar.r3();
        }
    }

    private void k3() {
        a aVarV = a.m(F()).l0(U0(dc2.p)).P(U0(this.u0.o() != 2 ? dc2.w1 : dc2.v1)).j("", "www.example.com", 1).d0(dc2.U8, new a.c() { // from class: ly
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                py.e3(this.a, view, dVar);
            }
        }).V(dc2.U0, null);
        if (this.u0.o() == 2) {
            aVarV.z(dc2.c0, false);
        }
        aVarV.m0();
    }

    private List l3(int i, w43 w43Var) {
        String strU0;
        ArrayList arrayList = new ArrayList();
        if (i == 3) {
            strU0 = U0(dc2.y1);
        } else {
            strU0 = U0(i == 2 ? dc2.z1 : dc2.x1);
        }
        arrayList.add(new jc3(1, U0(dc2.u1), strU0));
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
                arrayList.add(new l82(U0(this.u0.o() != 2 ? dc2.T : dc2.z4)));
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
        a.m(F()).l0(q03.e(str)).j0(new String[]{U0(dc2.P), U0(dc2.w0), U0(dc2.c0)}, q3(this.u0.m(str)), new a.InterfaceC0033a() { // from class: jy
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                py pyVar = this.a;
                pyVar.u0.l(str, pyVar.p3(i));
            }
        }).d0(dc2.U8, null).Z(dc2.d3, new View.OnClickListener() { // from class: ky
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.u0.s(str);
            }
        }).m0();
    }

    public static List n3(Context context) {
        ex2 ex2Var = new ex2(context, py.class, dc2.Qc, dc2.hd, dc2.u1);
        ex2Var.b(1, dc2.u1, new String[0]);
        ex2Var.b(2, dc2.p, new String[0]);
        return ex2Var.f();
    }

    private void o3() {
        this.u0.n().g(Y0(), new fx1() { // from class: my
            @Override // defpackage.fx1
            public final void a(Object obj) {
                py.d3(this.a, (Integer) obj);
            }
        });
        this.u0.q().g(Y0(), new fx1() { // from class: ny
            @Override // defpackage.fx1
            public final void a(Object obj) {
                py pyVar = this.a;
                pyVar.s3(pyVar.l3(pyVar.u0.o(), (w43) obj));
            }
        });
    }

    private int q3(int i) {
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s3(List list) {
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
        st1Var.L(jc3.class, new lc3(new gz1() { // from class: hy
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                py.f3(this.a, view2, i, (jc3) obj);
            }
        }));
        this.v0.L(m13.class, new o13(new a03() { // from class: iy
            @Override // defpackage.a03
            public final void a(Object obj) {
                this.a.m3((String) obj);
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
        qe3.b(pe3Var, U0(dc2.u1));
    }

    public final int p3(int i) {
        if (i == 2) {
            return 3;
        }
        return i == 1 ? 2 : 1;
    }

    public final void r3() {
        a.m(F()).k0(dc2.u1).j0(new String[]{U0(dc2.P), U0(dc2.w0), U0(dc2.c0)}, q3(this.u0.o()), new a.InterfaceC0033a() { // from class: oy
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                py pyVar = this.a;
                pyVar.u0.t(pyVar.p3(i));
            }
        }).m0();
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.u0 = (qy) new k(this, sg1.n()).a(qy.class);
    }
}
