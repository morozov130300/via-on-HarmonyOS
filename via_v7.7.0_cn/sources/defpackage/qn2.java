package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.k;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class qn2 extends ag2 {
    public ao2 u0;
    public st1 v0;
    public boolean w0 = false;
    public boolean x0 = false;

    public static Bundle A3(String str, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putString("script_id", str);
        if (z) {
            bundle.putBoolean("view_dependencies", true);
        }
        return bundle;
    }

    private void C3(List list) {
        e.C0016e c0016eB = e.b(new zm2(this.v0.H(), list));
        this.v0.M(list);
        c0016eB.c(this.v0);
    }

    public static /* synthetic */ void e3(qn2 qn2Var, rq2 rq2Var, View view, a.d dVar) {
        String[] strArr;
        qn2Var.getClass();
        if (!rq2Var.b() || (strArr = dVar.c) == null || strArr.length <= 0) {
            return;
        }
        qn2Var.u0.P(rq2Var, strArr[0]);
    }

    public static /* synthetic */ void f3(qn2 qn2Var, String str, Boolean bool) {
        qn2Var.getClass();
        if (bool.booleanValue()) {
            return;
        }
        ab2.s(qn2Var.F(), qn2Var.V0(dc2.p5, pn0.b(str, null, null)), mb2.r2);
    }

    public static /* synthetic */ void g3(qn2 qn2Var, yl2 yl2Var, View view) {
        qn2Var.getClass();
        FragmentUtils.j(qn2Var, b11.class, b11.b3(yl2Var.b()));
    }

    public static /* synthetic */ void n3(qn2 qn2Var, String str, Bundle bundle) {
        if (bundle != null) {
            qn2Var.getClass();
            if (bundle.containsKey("id")) {
                int i = bundle.getInt("id");
                qn2Var.u0.I(i);
                qn2Var.I0().y1("editor_result", kv.b().d("id", i).a());
            }
        }
        qn2Var.I0().x("script_result_v2");
    }

    public static /* synthetic */ void o3(qn2 qn2Var, yl2 yl2Var, View view, a.d dVar) {
        qn2Var.getClass();
        qn2Var.v3(yl2Var.d());
    }

    public static /* synthetic */ void r3(final qn2 qn2Var, View view, int i, jc3 jc3Var) {
        qn2Var.getClass();
        int iD = jc3Var.d();
        if (iD == 3) {
            qn2Var.u3();
            return;
        }
        if (iD == 4) {
            qn2Var.w3();
            return;
        }
        if (iD == 6) {
            qn2Var.B3();
            return;
        }
        if (iD == 5) {
            ((c03) qn2Var.u0.F().n(j4.b()).t(ji2.a(qn2Var.Y0()))).a(new l20() { // from class: pn2
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    this.c.F3(((Long) obj).longValue());
                }
            }, new qx2());
            return;
        }
        if (iD == 1 || iD == 2) {
            qn2Var.s3(iD == 1);
        }
    }

    private List t3() {
        ArrayList arrayList = new ArrayList();
        tq2 tq2VarE = this.u0.E();
        if (tq2VarE != null) {
            arrayList.add(new jc3(5, tq2VarE.g(), tq2VarE.i()));
            String strY3 = y3(this.u0.H());
            if (strY3.isEmpty()) {
                String strY4 = y3(this.u0.D());
                strY3 = strY4.isEmpty() ? U0(dc2.c3) : V0(dc2.a3, strY4);
            }
            arrayList.add(new jc3(3, U0(dc2.Ob), strY3));
        }
        List listA = this.u0.A();
        arrayList.add(new l82(U0(dc2.W7)));
        if (listA != null && !listA.isEmpty()) {
            arrayList.addAll(listA);
        }
        arrayList.add(new jc3(1, mb2.l, U0(dc2.k)));
        List listZ = this.u0.z();
        arrayList.add(new l82(U0(dc2.D4)));
        if (listZ != null && !listZ.isEmpty()) {
            arrayList.addAll(listZ);
        }
        arrayList.add(new jc3(2, mb2.l, U0(dc2.h)));
        List listB = this.u0.B();
        if (!listB.isEmpty()) {
            arrayList.add(new l82(U0(dc2.rb)));
            arrayList.addAll(listB);
        }
        List listC = this.u0.C();
        if (!listC.isEmpty()) {
            arrayList.add(new l82(U0(dc2.Db)));
            arrayList.addAll(listC);
        }
        arrayList.add(new l82(U0(dc2.Oc)));
        arrayList.add(new jc3(4, U0(dc2.g4)));
        arrayList.add(new jc3(6, U0(dc2.vb)));
        return arrayList;
    }

    public static Bundle z3(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("id", i);
        return bundle;
    }

    public final void B3() {
        a.m(F()).k0(dc2.vb).O(dc2.e2).d0(dc2.U8, new a.c() { // from class: gn2
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                this.a.u0.N();
            }
        }).V(dc2.U0, null).m0();
    }

    public final void D3() {
        C3(t3());
        if (this.w0) {
            return;
        }
        this.w0 = true;
        if (this.x0) {
            List listH = this.v0.H();
            int size = listH.size();
            final int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                }
                Object obj = listH.get(i);
                if ((obj instanceof yl2) && !((yl2) obj).e()) {
                    break;
                } else {
                    i++;
                }
            }
            if (i >= 0) {
                this.t0.post(new Runnable() { // from class: bn2
                    @Override // java.lang.Runnable
                    public final void run() {
                        sn3.S(this.c.t0, i);
                    }
                });
            }
        }
    }

    public final void E3(final yl2 yl2Var, int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m22.a(U0(dc2.D7), yl2Var.d()));
        boolean z = false;
        if (yl2Var.b() != null && !yl2Var.b().isEmpty()) {
            File file = new File(yl2Var.b());
            if (!file.exists()) {
                if (yl2Var.e()) {
                    yl2Var.f(false);
                    this.v0.m(i);
                }
                a.m(F()).k0(dc2.Ab).O(dc2.X1).d0(dc2.J3, new a.c() { // from class: mn2
                    @Override // com.tuyafeng.support.dialog.a.c
                    public final void a(View view, a.d dVar) {
                        qn2.o3(this.a, yl2Var, view, dVar);
                    }
                }).V(dc2.U0, null).Z(dc2.z2, new View.OnClickListener() { // from class: nn2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ab2.a(this.a.F(), yl2Var.d());
                    }
                }).m0();
                return;
            }
            arrayList.add(m22.a(U0(dc2.r5), file.getAbsolutePath()));
            arrayList.add(m22.a(U0(dc2.Af), le3.a(F(), file.lastModified())));
            arrayList.add(m22.a(U0(dc2.m7), uu.w(F(), file.length())));
            z = true;
        }
        if (!yl2Var.e()) {
            yl2Var.f(true);
            this.v0.m(i);
        }
        a aVarD0 = a.m(F()).k0(dc2.Ab).P(f53.c(arrayList)).d0(dc2.U8, null);
        if (z) {
            aVarD0.Z(dc2.Xf, new View.OnClickListener() { // from class: on2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qn2.g3(this.a, yl2Var, view);
                }
            });
        }
        aVarD0.m0();
    }

    public final void F3(long j) {
        ArrayList arrayList = new ArrayList();
        tq2 tq2VarE = this.u0.E();
        arrayList.add(m22.a(U0(dc2.s8), tq2VarE.g()));
        arrayList.add(m22.a(U0(dc2.Rf), tq2VarE.i()));
        if (!TextUtils.isEmpty(tq2VarE.c())) {
            arrayList.add(m22.a(U0(dc2.t6), tq2VarE.c()));
        }
        if (!TextUtils.isEmpty(tq2VarE.h())) {
            arrayList.add(m22.a(U0(dc2.Vd), tq2VarE.h()));
        }
        if (!TextUtils.isEmpty(tq2VarE.b())) {
            arrayList.add(m22.a(U0(dc2.Y3), tq2VarE.b()));
        }
        arrayList.add(m22.a(U0(dc2.Af), le3.a(F(), tq2VarE.f())));
        arrayList.add(m22.a(U0(dc2.L2), le3.a(F(), tq2VarE.a())));
        if (j != 0) {
            arrayList.add(m22.a(U0(dc2.m7), uu.w(F(), j)));
        }
        a.m(F()).k0(dc2.ec).P(f53.c(arrayList)).d0(dc2.U8, null).m0();
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        int i = t0() == null ? -1 : t0().getInt("id", -1);
        String string = t0() != null ? t0().getString("script_id", null) : null;
        if (i == -1 && f53.f(string)) {
            return;
        }
        boolean z = false;
        if (t0() != null && t0().getBoolean("view_dependencies", false)) {
            z = true;
        }
        this.x0 = z;
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        this.v0 = new st1(Collections.EMPTY_LIST);
        lc3 lc3Var = new lc3();
        lc3Var.q(new gz1() { // from class: an2
            @Override // defpackage.gz1
            public final void a(View view2, int i2, Object obj) {
                qn2.r3(this.a, view2, i2, (jc3) obj);
            }
        });
        this.v0.L(jc3.class, lc3Var);
        sq2 sq2Var = new sq2();
        sq2Var.q(new gz1() { // from class: hn2
            @Override // defpackage.gz1
            public final void a(View view2, int i2, Object obj) {
                this.a.x3((rq2) obj);
            }
        });
        this.v0.L(rq2.class, sq2Var);
        this.v0.L(l82.class, new m82());
        zl2 zl2Var = new zl2();
        zl2Var.q(new gz1() { // from class: in2
            @Override // defpackage.gz1
            public final void a(View view2, int i2, Object obj) {
                this.a.E3((yl2) obj, i2);
            }
        });
        this.v0.L(yl2.class, zl2Var);
        this.t0.setAdapter(this.v0);
        this.u0.G().g(Y0(), new fx1() { // from class: jn2
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.D3();
            }
        });
        ao2 ao2Var = this.u0;
        if (string != null) {
            ao2Var.J(string);
        } else {
            ao2Var.I(i);
        }
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.c4);
    }

    public final void s3(final boolean z) {
        a.m(F()).k0(z ? dc2.k : dc2.h).j("https://*/*", U0(z ? dc2.V7 : dc2.A4), 1).d0(dc2.U8, new a.c() { // from class: fn2
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                this.a.u0.u(dVar.c[0], z);
            }
        }).V(dc2.U0, null).m0();
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.u0 = (ao2) new k(this, sg1.n()).a(ao2.class);
    }

    public void u3() {
        int iD = this.u0.D();
        int iH = this.u0.H();
        final int[] iArr = {0, 1, 2, 4};
        String[] strArr = new String[4];
        int i = 0;
        for (int i2 = 1; i2 < 4; i2++) {
            strArr[i2] = y3(iArr[i2]);
            if (iH == iArr[i2]) {
                i = i2;
            }
        }
        String strY3 = y3(iD);
        strArr[0] = strY3.isEmpty() ? U0(dc2.c3) : V0(dc2.a3, strY3);
        a.m(F()).k0(dc2.Ob).j0(strArr, i, new a.InterfaceC0033a() { // from class: en2
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i3, long j) {
                this.a.u0.O(iArr[i3]);
            }
        }).m0();
    }

    public final void v3(final String str) {
        ab2.p(F(), dc2.S3, mb2.R);
        ((c03) this.u0.x(str).t(ji2.a(Y0()))).a(new l20() { // from class: cn2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qn2.f3(this.c, str, (Boolean) obj);
            }
        }, new qx2());
    }

    public final void w3() {
        if (this.u0.E() == null) {
            return;
        }
        int iE = this.u0.E().e();
        I0().z1("script_result_v2", this, new v51() { // from class: dn2
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                qn2.n3(this.a, str, bundle);
            }
        });
        FragmentUtils.j(this, ym2.class, ym2.m3(iE));
    }

    public final void x3(final rq2 rq2Var) {
        a aVarM = a.m(F());
        aVarM.k0(dc2.c4);
        if (rq2Var.b()) {
            aVarM.j(rq2Var.a(), U0(rq2Var.c() ? dc2.V7 : dc2.A4), 1);
        } else {
            aVarM.P(rq2Var.a());
        }
        aVarM.Z(dc2.d3, new View.OnClickListener() { // from class: kn2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.u0.w(rq2Var);
            }
        });
        if (rq2Var.b()) {
            aVarM.V(dc2.U0, null);
            aVarM.d0(dc2.U8, new a.c() { // from class: ln2
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    qn2.e3(this.a, rq2Var, view, dVar);
                }
            });
        } else {
            aVarM.d0(dc2.U8, null);
        }
        aVarM.m0();
    }

    public final String y3(int i) {
        if (i == 1) {
            return "document-start";
        }
        if (i == 2) {
            return "document-end";
        }
        if (i != 4) {
            return i != 8 ? "" : "context-menu";
        }
        return "document-idle";
    }
}
