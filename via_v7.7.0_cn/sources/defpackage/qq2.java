package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import com.tuyafeng.support.dialog.a;
import com.tuyafeng.support.utils.FragmentUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class qq2 extends ag2 {
    public boolean A0 = false;
    public final gc0 B0 = new gc0(this);
    public List u0;
    public st1 v0;
    public tl2 w0;
    public r82 x0;
    public View y0;
    public boolean z0;

    public static /* synthetic */ f12 A3(qq2 qq2Var, int i, il2 il2Var) {
        tl2 tl2Var = qq2Var.w0;
        if (i <= 0) {
            i = tl2Var.b(il2Var);
        } else if (!tl2Var.k(i, il2Var)) {
            i = 0;
        }
        return f12.f(i > 0 ? qq2Var.w0.j(i) : null);
    }

    public static /* synthetic */ void C3(qq2 qq2Var, View view, int i, long j) {
        qq2Var.x0.y("scripts", new int[]{0, 1, 3, 7, 15}[i] * 86400000);
        qq2Var.p4(qq2Var.T3());
    }

    public static /* synthetic */ void D3(qq2 qq2Var, f12 f12Var) {
        qq2Var.getClass();
        if (f12Var.d()) {
            tq2 tq2Var = (tq2) f12Var.b();
            int iE4 = qq2Var.e4(tq2Var.e());
            List list = qq2Var.u0;
            if (iE4 < 0) {
                list.add(0, tq2Var);
            } else {
                list.set(iE4, tq2Var);
            }
            qq2Var.p4(qq2Var.T3());
        }
    }

    public static /* synthetic */ void E3(qq2 qq2Var, String str, String str2, f12 f12Var) {
        qq2Var.getClass();
        if (!f12Var.d()) {
            ab2.s(qq2Var.F(), qq2Var.V0(dc2.c7, str), mb2.r2);
            return;
        }
        ab2.s(qq2Var.F(), qq2Var.V0(dc2.d7, str), mb2.L1);
        qq2Var.j4(((tq2) f12Var.b()).e());
        qq2Var.V3(str2, str);
    }

    public static /* synthetic */ void F3(qq2 qq2Var, List list) {
        int i = 0;
        int i2 = (qq2Var.A0 || qq2Var.t0() == null) ? 0 : qq2Var.t0().getInt("id", 0);
        int size = list.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            tq2 tq2Var = (tq2) list.get(i4);
            tq2Var.r(qq2Var.w0.w(tq2Var.e()));
            if (tq2Var.e() == i2) {
                i3 = i4;
            }
        }
        qq2Var.u0.clear();
        qq2Var.u0.addAll(list);
        List listT3 = qq2Var.T3();
        qq2Var.p4(listT3);
        if (i3 >= 0) {
            Iterator it = listT3.iterator();
            while (it.hasNext() && !(it.next() instanceof uq2)) {
                i++;
            }
            sn3.S(qq2Var.t0, i + i3);
        }
        qq2Var.A0 = true;
    }

    public static /* synthetic */ void G3(qq2 qq2Var, int i) {
        tl2 tl2Var = qq2Var.w0;
        tl2Var.J(tl2Var.A(i));
    }

    public static /* synthetic */ void H3(qq2 qq2Var, List list, View view, a.d dVar) {
        qq2Var.getClass();
        if (list.size() == 1) {
            qq2Var.s4(list);
            return;
        }
        int[] iArr = dVar.a;
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            arrayList.add((tq2) list.get(i));
        }
        qq2Var.s4(arrayList);
    }

    public static /* synthetic */ boolean J3(final qq2 qq2Var, final View view, int i, uq2 uq2Var) {
        qq2Var.getClass();
        final tq2 tq2VarA = uq2Var.a();
        a aVarM = a.m(view.getContext());
        ArrayList arrayList = new ArrayList();
        final String strB = tq2VarA.b();
        boolean z = (strB == null || strB.isEmpty()) ? false : true;
        if (z) {
            arrayList.add(new ds1(2, qq2Var.U0(dc2.sf), mb2.C1));
        }
        if (tq2VarA.c() != null && !tq2VarA.c().isEmpty()) {
            arrayList.add(new ds1(3, qq2Var.U0(dc2.r6), mb2.C0));
        }
        if (z) {
            arrayList.add(new ds1(4, qq2Var.U0(dc2.z2), mb2.J));
        }
        arrayList.add(new ds1(5, qq2Var.U0(dc2.d3), mb2.N, true));
        aVarM.I(arrayList, new a.InterfaceC0033a() { // from class: ep2
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i2, long j) {
                qq2.M3(this.a, tq2VarA, strB, view, view2, i2, j);
            }
        });
        aVarM.p0(view);
        return true;
    }

    public static /* synthetic */ void K3(qq2 qq2Var, View view, int i, long j) {
        if (i == 0) {
            qq2Var.W3(-1);
            return;
        }
        if (i == 1) {
            qq2Var.d4();
        } else if (i != 2) {
            qq2Var.getClass();
        } else {
            qq2Var.c4();
        }
    }

    public static /* synthetic */ void L3(qq2 qq2Var, il2 il2Var, boolean z, tq2 tq2Var, View view, a.d dVar) {
        int iE;
        if (z) {
            qq2Var.getClass();
            iE = tq2Var.e();
        } else {
            iE = 0;
        }
        qq2Var.Q3(il2Var, iE);
    }

    public static /* synthetic */ void M3(qq2 qq2Var, tq2 tq2Var, String str, View view, View view2, int i, long j) {
        if (j == 2) {
            qq2Var.q4(tq2Var);
            return;
        }
        if (j == 3) {
            qq2Var.k4(tq2Var);
            return;
        }
        if (j == 4) {
            ab2.a(qq2Var.F(), str);
        } else if (j == 5) {
            qq2Var.U3(view, tq2Var);
        } else {
            qq2Var.getClass();
        }
    }

    public static /* synthetic */ void N3(qq2 qq2Var, m22 m22Var) {
        qq2Var.getClass();
        qq2Var.o4((il2) m22Var.a, (tq2) m22Var.b);
    }

    public static /* synthetic */ void O3(qq2 qq2Var, tq2 tq2Var) {
        qq2Var.w0.s(tq2Var.e());
        qq2Var.w0.u();
    }

    public static /* synthetic */ void P3(final qq2 qq2Var) {
        ab2.p(qq2Var.F(), dc2.xf, mb2.L1);
        l7.b(new Runnable() { // from class: cq2
            @Override // java.lang.Runnable
            public final void run() {
                this.c.w0.I();
            }
        });
        qq2Var.z0 = false;
    }

    public static Bundle S3(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("id", i);
        return bundle;
    }

    private List T3() {
        boolean z;
        if (this.u0.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.u0.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (((tq2) it.next()).b() != null) {
                z = true;
                break;
            }
        }
        boolean zA = this.x0.f2().A();
        arrayList.add(new u73(1, U0(dc2.l4), zA));
        this.y0.setVisibility(z ? 0 : 8);
        if (z) {
            arrayList.add(new jc3(2, U0(dc2.uf), e00.c(F(), db2.h, b4())));
        }
        arrayList.add(new l82(U0(dc2.Tc)));
        Iterator it2 = this.u0.iterator();
        while (it2.hasNext()) {
            arrayList.add(new uq2((tq2) it2.next(), zA));
        }
        return arrayList;
    }

    public static List Y3(Context context) {
        ex2 ex2Var = new ex2(context, qq2.class, dc2.Tc);
        ex2Var.b(1, dc2.l4, new String[0]);
        ex2Var.b(2, dc2.uf, new String[0]);
        return ex2Var.f();
    }

    private int b4() {
        long jW = this.x0.w("scripts");
        int[] iArr = {0, 1, 3, 7, 15};
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            if (jW >= iArr[i2] * 86400000) {
                i = i2;
            }
        }
        return i;
    }

    public static /* synthetic */ void d3(qq2 qq2Var, Uri uri) {
        if (uri == null) {
            qq2Var.getClass();
        } else {
            qq2Var.f4(q01.i(qq2Var.F(), uri));
        }
    }

    public static /* synthetic */ void g3(qq2 qq2Var, String str, Bundle bundle) {
        if (bundle != null) {
            qq2Var.getClass();
            if (bundle.containsKey("id")) {
                qq2Var.j4(bundle.getInt("id"));
            }
        }
        qq2Var.I0().x("script_result_v2");
    }

    public static /* synthetic */ f12 h3(qq2 qq2Var, String str, boolean z, int i, f12 f12Var) {
        qq2Var.getClass();
        if (!f12Var.d()) {
            return f12.f(null);
        }
        il2 il2VarE = il2.e((String) f12Var.b(), str);
        if (il2VarE == null) {
            return f12.f(null);
        }
        il2VarE.f(z);
        tl2 tl2Var = qq2Var.w0;
        if (i <= 0) {
            i = tl2Var.b(il2VarE);
        } else if (!tl2Var.k(i, il2VarE)) {
            i = 0;
        }
        if (i <= 0) {
            return f12.f(null);
        }
        tq2 tq2VarJ = qq2Var.w0.j(i);
        if (tq2VarJ != null) {
            tq2VarJ.r(qq2Var.w0.w(i));
        }
        return f12.f(tq2VarJ);
    }

    public static /* synthetic */ void i3(qq2 qq2Var, String str, Bundle bundle) {
        if (bundle != null) {
            qq2Var.getClass();
            if (bundle.containsKey("id")) {
                qq2Var.j4(bundle.getInt("id"));
            }
        }
        qq2Var.I0().x("editor_result");
    }

    private void i4() {
        ((c03) nz2.k(new Callable() { // from class: lq2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.w0.p();
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: mq2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qq2.F3(this.c, (List) obj);
            }
        }, new c73());
    }

    public static /* synthetic */ void j3(qq2 qq2Var, View view, int i, u73 u73Var) {
        qq2Var.getClass();
        if (u73Var.d() != 1) {
            return;
        }
        so3 so3VarF2 = qq2Var.x0.f2();
        so3VarF2.b0(true ^ u73Var.j());
        qq2Var.x0.T1(so3VarF2);
        qq2Var.p4(qq2Var.T3());
    }

    public static /* synthetic */ void m3(qq2 qq2Var, View view, a.d dVar) {
        qq2Var.getClass();
        String[] strArr = dVar.c;
        if (strArr == null || strArr.length < 1) {
            return;
        }
        String strTrim = strArr[0].trim();
        if (sj3.a.u(strTrim)) {
            qq2Var.g4(strTrim);
        } else {
            ab2.p(qq2Var.F(), dc2.Ef, mb2.r2);
        }
    }

    public static /* synthetic */ void n3(qq2 qq2Var, uq2 uq2Var, View view, a.d dVar) {
        qq2Var.getClass();
        qq2Var.h4(uq2Var.a().b(), uq2Var.a().e());
    }

    private void n4(jc3 jc3Var, int i) {
        a.m(F()).k0(dc2.uf).h0(db2.h, b4(), new a.InterfaceC0033a() { // from class: nq2
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i2, long j) {
                qq2.C3(this.a, view, i2, j);
            }
        }).m0();
    }

    public static /* synthetic */ void o3(final qq2 qq2Var, String str, final String str2, Boolean bool) {
        qq2Var.getClass();
        if (bool.booleanValue()) {
            return;
        }
        ab2.t(qq2Var.F(), qq2Var.V0(dc2.a7, str), mb2.r2, dc2.Xf, new View.OnClickListener() { // from class: iq2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                qq2.p3(this.a, str2, view);
            }
        });
    }

    public static /* synthetic */ void p3(qq2 qq2Var, String str, View view) {
        qq2Var.getClass();
        FragmentUtils.j(qq2Var, qn2.class, qn2.A3(str, true));
    }

    private void p4(List list) {
        e.C0016e c0016eB = e.b(new vq2(this.v0.H(), list));
        this.v0.M(list);
        c0016eB.c(this.v0);
        a3(list.isEmpty());
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0057  */
    /* JADX WARN: Code duplicated, block: B:40:0x005c A[ORIG_RETURN, RETURN] */
    public static /* synthetic */ String s3(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        try {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                int i2 = 0;
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        i++;
                        if (i2 == 0) {
                            if (line.startsWith("// ==UserScript==")) {
                                i2 = 1;
                            }
                            if (i2 == 0 && i > 32) {
                                break;
                            }
                        }
                        sb.append(line);
                        sb.append("\n");
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            try {
                                th.addSuppressed(th2);
                            } catch (Exception e) {
                                e = e;
                                i = i2;
                                e.printStackTrace();
                                df1.a(inputStream);
                                if (i != 0) {
                                    return sb.toString();
                                }
                                return "";
                            }
                        }
                        throw th;
                    }
                }
                i = i2;
                bufferedReader.close();
            } catch (Throwable th3) {
                df1.a(inputStream);
                throw th3;
            }
        } catch (Exception e2) {
            e = e2;
        }
        df1.a(inputStream);
        if (i != 0) {
            return sb.toString();
        }
        return "";
    }

    public static /* synthetic */ void t3(qq2 qq2Var, View view, int i, boolean z, uq2 uq2Var) {
        qq2Var.getClass();
        int iE4 = qq2Var.e4(uq2Var.a().e());
        if (iE4 >= 0) {
            ((tq2) qq2Var.u0.get(iE4)).n(z);
        }
        uq2Var.a().n(z);
        qq2Var.w0.l(uq2Var.a().e(), z);
    }

    public static /* synthetic */ void v3(final qq2 qq2Var, final tq2 tq2Var) {
        qq2Var.getClass();
        l7.b(new Runnable() { // from class: wp2
            @Override // java.lang.Runnable
            public final void run() {
                qq2.O3(this.c, tq2Var);
            }
        });
        int iE4 = qq2Var.e4(tq2Var.e());
        if (iE4 >= 0) {
            qq2Var.u0.remove(iE4);
            qq2Var.p4(qq2Var.T3());
        }
    }

    public static /* synthetic */ void w3(final qq2 qq2Var, View view, int i, final uq2 uq2Var) {
        qq2Var.getClass();
        if (uq2Var.a().k()) {
            a.m(qq2Var.F()).l0(uq2Var.a().g()).P(qq2Var.U0(dc2.mb)).d0(dc2.U8, new a.c() { // from class: dp2
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view2, a.d dVar) {
                    qq2.n3(this.a, uq2Var, view2, dVar);
                }
            }).V(dc2.U0, null).m0();
        } else {
            qq2Var.X3(uq2Var.a().e());
        }
    }

    public static /* synthetic */ void x3(qq2 qq2Var, View view, int i, jc3 jc3Var) {
        qq2Var.getClass();
        if (jc3Var.d() != 2) {
            return;
        }
        qq2Var.n4(jc3Var, i);
    }

    public static /* synthetic */ m22 y3(qq2 qq2Var, String str, String str2, int i) {
        qq2Var.getClass();
        il2 il2VarE = il2.e(str, str2);
        if (il2VarE == null) {
            return new m22(null, null);
        }
        tl2 tl2Var = qq2Var.w0;
        return new m22(il2VarE, i > 0 ? tl2Var.j(i) : tl2Var.r(il2VarE.d()));
    }

    public static /* synthetic */ void z3(qq2 qq2Var, m22 m22Var) {
        qq2Var.getClass();
        qq2Var.o4((il2) m22Var.a, (tq2) m22Var.b);
    }

    public final void Q3(final il2 il2Var, final int i) {
        final String strD = il2Var.d();
        final String strG = il2Var.c().g();
        ((c03) nz2.k(new Callable() { // from class: dq2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return qq2.A3(this.c, i, il2Var);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: eq2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qq2.E3(this.c, strG, strD, (f12) obj);
            }
        }, new c73());
    }

    public final void R3(View view) {
        a.m(F()).I(Arrays.asList(new ds1(0, U0(dc2.n), mb2.l), new ds1(1, U0(dc2.U6), mb2.J), new ds1(2, U0(dc2.T6), mb2.n0)), new a.InterfaceC0033a() { // from class: gp2
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i, long j) {
                qq2.K3(this.a, view2, i, j);
            }
        }).r0(view);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        this.u0 = new ArrayList();
        this.v0 = new st1(Collections.EMPTY_LIST);
        w73 w73Var = new w73();
        w73Var.q(new gz1() { // from class: cp2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                qq2.j3(this.a, view2, i, (u73) obj);
            }
        });
        this.v0.L(u73.class, w73Var);
        lc3 lc3Var = new lc3();
        lc3Var.q(new gz1() { // from class: np2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                qq2.x3(this.a, view2, i, (jc3) obj);
            }
        });
        this.v0.L(jc3.class, lc3Var);
        this.v0.L(l82.class, new m82());
        xq2 xq2Var = new xq2();
        xq2Var.v(new xq2.a() { // from class: yp2
            @Override // xq2.a
            public final void a(View view2, int i, boolean z, uq2 uq2Var) {
                qq2.t3(this.a, view2, i, z, uq2Var);
            }
        });
        xq2Var.q(new gz1() { // from class: jq2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                qq2.w3(this.a, view2, i, (uq2) obj);
            }
        });
        xq2Var.r(new hz1() { // from class: kq2
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return qq2.J3(this.a, view2, i, (uq2) obj);
            }
        });
        this.v0.L(uq2.class, xq2Var);
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
        i4();
    }

    public final void U3(View view, final tq2 tq2Var) {
        mj0.e(view, tq2Var.g(), new Runnable() { // from class: qp2
            @Override // java.lang.Runnable
            public final void run() {
                qq2.v3(this.c, tq2Var);
            }
        });
    }

    public final void V3(final String str, final String str2) {
        if (f53.f(str)) {
            return;
        }
        ((c03) nz2.k(new Callable() { // from class: gq2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(this.c.w0.J(str));
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: hq2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qq2.o3(this.c, str2, str, (Boolean) obj);
            }
        }, new qx2());
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.Tc));
        pe3Var.d(dc2.n, mb2.l, new View.OnClickListener() { // from class: oq2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.R3(view);
            }
        });
        int iJ = sn3.j();
        pe3Var.g(new ds1(iJ, U0(dc2.sf)), new View.OnClickListener() { // from class: pq2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.m4();
            }
        });
        this.y0 = pe3Var.findViewById(iJ);
    }

    public final void W3(int i) {
        I0().z1("script_result_v2", this, new v51() { // from class: pp2
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                qq2.g3(this.a, str, bundle);
            }
        });
        FragmentUtils.j(this, ym2.class, ym2.m3(i));
    }

    public final void X3(int i) {
        if (i <= 0) {
            return;
        }
        I0().z1("editor_result", this, new v51() { // from class: fp2
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                qq2.i3(this.a, str, bundle);
            }
        });
        FragmentUtils.j(this, qn2.class, qn2.z3(i));
    }

    public final pr1 Z3(final String str) {
        return pr1.i(new Callable() { // from class: xp2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return on0.c(str);
            }
        });
    }

    public final pr1 a4(final InputStream inputStream) {
        return pr1.i(new Callable() { // from class: fq2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return qq2.s3(inputStream);
            }
        });
    }

    public final void c4() {
        this.B0.b(new String[]{"text/plain", "application/javascript", "text/javascript"}, new gc0.a() { // from class: sp2
            @Override // gc0.a
            public final void a(Uri uri) {
                qq2.d3(this.a, uri);
            }
        });
    }

    public final void d4() {
        a.m(F()).k0(dc2.U6).j("", U0(dc2.Cf), 1).d0(dc2.U8, new a.c() { // from class: rp2
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                qq2.m3(this.a, view, dVar);
            }
        }).m0();
    }

    public final int e4(int i) {
        int size = this.u0.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((tq2) this.u0.get(i2)).e() == i) {
                return i2;
            }
        }
        return -1;
    }

    public final void f4(InputStream inputStream) {
        ab2.s(F(), U0(dc2.da), mb2.L1);
        ((as1) a4(inputStream).g(new n71() { // from class: tp2
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return this.c.l4((String) obj, null, 0);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.a(Y0()))).a(new l20() { // from class: up2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qq2.N3(this.c, (m22) obj);
            }
        }, new qx2());
    }

    public final void g4(String str) {
        h4(str, 0);
    }

    public final void h4(final String str, final int i) {
        ab2.s(F(), U0(dc2.da), mb2.L1);
        ((as1) Z3(str).g(new n71() { // from class: jp2
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return this.c.l4((String) obj, str, i);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.a(Y0()))).a(new l20() { // from class: kp2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qq2.z3(this.c, (m22) obj);
            }
        }, new qx2());
    }

    public final void j4(final int i) {
        tq2 tq2VarJ = this.w0.j(i);
        if (tq2VarJ == null) {
            return;
        }
        tq2VarJ.r(this.w0.w(i));
        int iE4 = e4(i);
        List list = this.u0;
        if (iE4 < 0) {
            list.add(0, tq2VarJ);
            p4(T3());
            if (this.t0.getLayoutManager() != null) {
                this.t0.getLayoutManager().y1(0);
            }
        } else {
            list.set(iE4, tq2VarJ);
            p4(T3());
        }
        l7.b(new Runnable() { // from class: ip2
            @Override // java.lang.Runnable
            public final void run() {
                qq2.G3(this.c, i);
            }
        });
    }

    public final void k4(tq2 tq2Var) {
        String strC = tq2Var.c();
        if (strC == null || strC.isEmpty()) {
            return;
        }
        uu.P(F(), strC);
    }

    public final pr1 l4(final String str, final String str2, final int i) {
        return pr1.i(new Callable() { // from class: vp2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return qq2.y3(this.c, str, str2, i);
            }
        });
    }

    public final void m4() {
        if (this.z0) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        for (tq2 tq2Var : this.u0) {
            if (tq2Var.j() && sj3.a.u(tq2Var.b())) {
                arrayList.add(tq2Var);
            }
        }
        if (arrayList.size() <= 0) {
            return;
        }
        a aVarM = a.m(F());
        aVarM.k0(dc2.sf);
        if (arrayList.size() == 1) {
            aVarM.P(V0(dc2.lb, ((tq2) arrayList.get(0)).g()));
        } else {
            int size = arrayList.size();
            String[] strArr = new String[size];
            int[] iArr = new int[size];
            for (int i = 0; i < size; i++) {
                strArr[i] = ((tq2) arrayList.get(i)).g();
                iArr[i] = i;
            }
            aVarM.S(strArr, iArr);
        }
        aVarM.d0(dc2.U8, new a.c() { // from class: hp2
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                qq2.H3(this.a, arrayList, view, dVar);
            }
        });
        aVarM.V(dc2.U0, null);
        aVarM.m0();
    }

    public final void o4(final il2 il2Var, final tq2 tq2Var) {
        if (il2Var == null) {
            ab2.p(F(), dc2.b7, mb2.r2);
            return;
        }
        a aVarK = mo2.k(F(), il2Var, tq2Var);
        if (aVarK == null) {
            return;
        }
        final boolean z = tq2Var != null;
        aVarK.d0(dc2.U8, new a.c() { // from class: zp2
            @Override // com.tuyafeng.support.dialog.a.c
            public final void a(View view, a.d dVar) {
                qq2.L3(this.a, il2Var, z, tq2Var, view, dVar);
            }
        });
        aVarK.V(dc2.U0, null);
        aVarK.m0();
    }

    public final void q4(tq2 tq2Var) {
        String strB = tq2Var.b();
        if (strB == null || strB.isEmpty()) {
            return;
        }
        h4(strB, tq2Var.e());
    }

    public final iw1 r4(tq2 tq2Var) {
        final String strB = tq2Var.b();
        final boolean zJ = tq2Var.j();
        final int iE = tq2Var.e();
        return iw1.x(new Callable() { // from class: aq2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f12.f(on0.c(strB));
            }
        }).C(new n71() { // from class: bq2
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return qq2.h3(this.c, strB, zJ, iE, (f12) obj);
            }
        }).I(tk2.c());
    }

    public final void s4(List list) {
        if (this.z0 || list == null || list.size() <= 0) {
            return;
        }
        this.z0 = true;
        ab2.p(F(), dc2.zf, mb2.L1);
        ((ax1) (list.size() == 1 ? r4((tq2) list.get(0)) : iw1.y(list).q(new n71() { // from class: lp2
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return this.c.r4((tq2) obj);
            }
        })).I(tk2.c()).E(j4.b()).N(ji2.a(this))).c(new l20() { // from class: mp2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                qq2.D3(this.c, (f12) obj);
            }
        }, new c73(), new h1() { // from class: op2
            @Override // defpackage.h1
            public final void run() {
                qq2.P3(this.a);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.w0 = kb3.c().b();
        this.x0 = sg1.j();
    }
}
