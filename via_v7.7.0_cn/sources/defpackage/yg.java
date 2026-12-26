package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.k;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class yg extends Fragment implements hf2.c {
    public com.tuyafeng.support.dialog.a A0;
    public wn0 B0;
    public se3 C0;
    public TextView D0;
    public TextView E0;
    public TextView F0;
    public TextView G0;
    public TextView H0;
    public TextView I0;
    public wf2 o0;
    public ii p0;
    public i q0;
    public zz r0;
    public RecyclerView s0;
    public View t0;
    public EditText u0;
    public st1 v0;
    public nt1 w0;
    public dh x0;
    public int y0 = 0;
    public boolean z0 = false;
    public final gc0 J0 = new gc0(this);
    public final ec0 K0 = new ec0(this, "text/html");

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements vn0 {
        public a() {
        }

        @Override // defpackage.vn0
        public boolean a(int i) {
            return yg.this.w0.d(i);
        }

        @Override // defpackage.vn0
        public void b(int i, boolean z) {
            if (yg.this.w0.j(i, z)) {
                yg.this.v0.n(i, Boolean.valueOf(z));
            }
        }

        @Override // defpackage.vn0
        public boolean c(int i) {
            return yg.this.w0.c() && !yg.this.p0.h0(i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends RecyclerView.t {
        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i, int i2) {
            if (i2 == 0 || yg.this.u0 == null || !yg.this.u0.hasFocus()) {
                return;
            }
            yg.this.u0.clearFocus();
            m6.c(yg.this.u0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements nt1.a {
        public d() {
        }

        @Override // nt1.a
        public void a(int i) {
            yg.this.F0.setText(i > 0 && (yg.this.J3() || ni.g(yg.this.p0.p0()) ? yg.this.v0.g() == i : yg.this.v0.g() - 1 == i) ? dc2.k3 : dc2.Fc);
            yg.this.G0.setEnabled(i > 0);
            yg.this.H0.setEnabled(i > 0);
            TextView textView = yg.this.H0;
            yg ygVar = yg.this;
            textView.setText(i == 0 ? ygVar.U0(dc2.d3) : ygVar.V0(dc2.g3, Integer.valueOf(i)));
            yg.this.I0.setEnabled(i > 0);
        }

        @Override // nt1.a
        public void b(boolean z) {
            yg.this.x0.C(z);
            yg.this.x0.D((!z || yg.this.J3() || yg.this.p0.b0() == 2) ? false : true);
            yg.this.v0.l();
            yg.this.S3(z);
            if (z) {
                a(yg.this.w0.a());
            }
        }
    }

    public static void O3(String str) {
        P3(str, 0, 0);
    }

    public static void P3(String str, int i, int i2) {
        xv.d().b("BOOKMARK_CACHE");
        xv.a().e("BOOKMARK_CACHE").f(180).d("folder", str).d("query", "").b("position", Math.max(i, 0)).b("offset", i2).a();
    }

    public static /* synthetic */ void Q2(final yg ygVar, final wi wiVar, View view, View view2, int i, long j) {
        ygVar.getClass();
        switch (i) {
            case 0:
            case 1:
                ygVar.o0.K(wiVar.g(), i != 1 ? 2 : 1);
                break;
            case 2:
                ygVar.M3(wiVar.c(), wiVar.b());
                break;
            case 3:
                if (ygVar.o0.z(new xc1(wiVar.g(), wiVar.e()))) {
                    ab2.p(ygVar.F(), dc2.s, mb2.o);
                }
                break;
            case 4:
                mj0.e(view, wiVar.e(), new Runnable() { // from class: kg
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.p0.Q(wiVar.c());
                    }
                });
                break;
            case 5:
                ab2.a(ygVar.F(), wiVar.g());
                break;
            case 6:
                rh1.k(ygVar.F(), wiVar.g());
                break;
        }
    }

    public static /* synthetic */ void R2(yg ygVar, String str, Bundle bundle) {
        ygVar.getClass();
        String string = bundle.getString("id");
        boolean z = bundle.getBoolean("folder_created", false);
        if (string != null || z) {
            ygVar.p0.n0();
        }
        Fragment fragmentH0 = ygVar.H0();
        yg ygVarH0 = ygVar;
        if (fragmentH0 != null) {
            ygVarH0 = ygVar.H0();
        }
        ygVarH0.I0().x(str);
    }

    public static /* synthetic */ void S2(yg ygVar, RecyclerView.d0 d0Var) {
        if (ygVar.J3()) {
            return;
        }
        ygVar.q0.H(d0Var);
    }

    public static /* synthetic */ void W2(final yg ygVar, View view) {
        if (view == ygVar.D0) {
            nt1 nt1Var = ygVar.w0;
            nt1Var.k(!nt1Var.c());
            return;
        }
        if (view == ygVar.F0) {
            int i = (ni.g(ygVar.p0.p0()) || ygVar.J3()) ? 0 : 1;
            int iG = ygVar.v0.g();
            if (iG == i) {
                return;
            }
            int i2 = iG - i;
            int iA = ygVar.w0.a();
            nt1 nt1Var2 = ygVar.w0;
            if (i2 == iA) {
                nt1Var2.l(i, iG);
            } else {
                nt1Var2.f(i, iG);
            }
            ygVar.v0.q(i, i2);
            return;
        }
        if (view == ygVar.H0) {
            nt1 nt1Var3 = ygVar.w0;
            final ii iiVar = ygVar.p0;
            Objects.requireNonNull(iiVar);
            mj0.f(view, nt1Var3, new m20() { // from class: ag
                @Override // defpackage.m20
                public final void accept(Object obj) {
                    iiVar.R((int[]) obj);
                }
            });
            return;
        }
        if (view == ygVar.G0) {
            ygVar.L3();
            return;
        }
        if (view == ygVar.E0) {
            ygVar.X3();
        } else if (view == ygVar.I0) {
            int[] iArrB = ygVar.w0.b(false);
            Arrays.sort(iArrB);
            ((as1) ygVar.p0.a0(iArrB).k(new n71() { // from class: bg
                @Override // defpackage.n71
                public final Object apply(Object obj) {
                    return yg.p3((List) obj);
                }
            }).q(ji2.a(ygVar.Y0()))).b(new l20() { // from class: cg
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    this.c.o0.L((List) obj);
                }
            });
        }
    }

    public static /* synthetic */ void X2(yg ygVar, List list) {
        int i;
        boolean z;
        int i2;
        ygVar.getClass();
        Iterator it = list.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                z = true;
                break;
            } else if (!((tf) it.next()).i()) {
                z = false;
                break;
            }
        }
        if (ygVar.w0.c()) {
            nt1 nt1Var = ygVar.w0;
            if (z) {
                nt1Var.k(false);
            } else {
                nt1Var.n();
            }
        }
        ygVar.r0.setSearchVisible(ygVar.J3() || !list.isEmpty());
        ygVar.D0.setEnabled(!z);
        if (ygVar.w0.c()) {
            ygVar.x0.D((ygVar.J3() || ygVar.p0.b0() == 2) ? false : true);
            ygVar.v0.M(list);
            ygVar.v0.l();
        } else {
            androidx.recyclerview.widget.e.C0016e c0016eB = androidx.recyclerview.widget.e.b(new vf(ygVar.v0.H(), list));
            ygVar.v0.M(list);
            c0016eB.c(ygVar.v0);
        }
        if (ygVar.z0) {
            return;
        }
        ygVar.z0 = true;
        Bundle bundleC = xv.d().c("BOOKMARK_CACHE");
        if (bundleC != null) {
            int i3 = bundleC.getInt("position", 0);
            i2 = bundleC.getInt("offset", 0);
            i = i3;
        } else {
            i2 = 0;
        }
        ygVar.R3(i, i2);
    }

    public static /* synthetic */ void Z2(yg ygVar, View view, int i, tf tfVar) {
        if (ygVar.w0.c()) {
            if (tfVar.i()) {
                return;
            }
            ygVar.w0.h(i);
            ygVar.v0.n(i, Boolean.valueOf(ygVar.w0.d(i)));
            return;
        }
        if (tfVar.a() != null) {
            if (ygVar.J3()) {
                ygVar.u0.setText((CharSequence) null);
            }
            ygVar.p0.i0(tfVar.a());
        } else if (tfVar.b() != null) {
            ygVar.o0.K(tfVar.b().g(), 0);
        }
    }

    public static /* synthetic */ void a3(yg ygVar, CharSequence charSequence) {
        if (ygVar.z0) {
            ygVar.p0.q0(charSequence.toString());
        }
    }

    public static /* synthetic */ List c3(int i, List list) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            arrayList.add(new ni3((String) list.get(i2), i2 == 0 ? i : 3));
            i2++;
        }
        return arrayList;
    }

    public static /* synthetic */ void d3(final yg ygVar, final ni niVar, View view, View view2, int i, long j) {
        ygVar.getClass();
        if (i == 0 || i == 1) {
            final int i2 = i != 0 ? 1 : 2;
            ((as1) ygVar.p0.c0(niVar.b()).k(new n71() { // from class: gg
                @Override // defpackage.n71
                public final Object apply(Object obj) {
                    return yg.c3(i2, (List) obj);
                }
            }).q(ji2.a(ygVar.Y0()))).b(new l20() { // from class: ig
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    this.c.o0.L((List) obj);
                }
            });
            return;
        }
        if (i == 2) {
            ygVar.N3(niVar.b(), null);
            return;
        }
        if (i == 4) {
            mj0.g(view.getContext(), ygVar.V0(dc2.e3, niVar.e()), dc2.d3, new Runnable() { // from class: jg
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.p0.P(niVar.b());
                }
            }).p0(view);
        } else if (i == 3) {
            String strE = niVar.e();
            if (ygVar.o0.z(new xc1(g43.e(niVar.b(), strE), strE))) {
                ab2.p(ygVar.F(), dc2.s, mb2.o);
            }
        }
    }

    public static /* synthetic */ void e3(yg ygVar, String str, Bundle bundle) {
        ygVar.getClass();
        String string = bundle.getString("result_id");
        String strP0 = ygVar.p0.p0();
        if (string != null && !dw1.a(string, strP0)) {
            int[] iArrB = ygVar.w0.b(false);
            ygVar.v0.g();
            for (int i : iArrB) {
            }
            ygVar.p0.m0(iArrB, string);
        }
        ygVar.x2().I0().x(au2.x0);
    }

    public static /* synthetic */ boolean h3(yg ygVar, View view, int i, tf tfVar) {
        if (ygVar.w0.c()) {
            ygVar.B0.n(true, i);
            return true;
        }
        if (tfVar.a() == null) {
            if (tfVar.b() != null) {
                ygVar.U3(tfVar.b(), view, i);
            }
            return true;
        }
        if (!ni.g(ygVar.p0.p0()) && i <= 0) {
            return false;
        }
        ygVar.T3(tfVar.a(), view, i);
        return true;
    }

    public static /* synthetic */ void i3(yg ygVar, View view, int i, long j) {
        ygVar.getClass();
        if (j == 1) {
            ygVar.N3(null, ygVar.p0.p0());
            return;
        }
        if (j == 2) {
            ygVar.Y3();
            return;
        }
        if (j == 3) {
            ygVar.F3();
            return;
        }
        if (j == 4) {
            ygVar.D3();
            return;
        }
        if (j == 5) {
            ygVar.M3(null, ygVar.p0.p0());
            return;
        }
        if (j == 6 || j == 7) {
            int i2 = j == 6 ? 0 : 1;
            ygVar.x0.z(i2);
            st1 st1Var = ygVar.v0;
            st1Var.r(0, st1Var.g(), Integer.valueOf(i2));
            ygVar.p0.u0(i2);
        }
    }

    public static /* synthetic */ void k3(yg ygVar, Uri uri) {
        if (uri == null) {
            ygVar.getClass();
        } else {
            ygVar.Z3();
            ygVar.p0.e0(q01.i(ygVar.F(), uri));
        }
    }

    public static /* synthetic */ void l3(yg ygVar, String str, Bundle bundle) {
        ygVar.getClass();
        if (bundle.getString("id") != null) {
            ygVar.p0.n0();
        }
        Fragment fragmentH0 = ygVar.H0();
        yg ygVarH0 = ygVar;
        if (fragmentH0 != null) {
            ygVarH0 = ygVar.H0();
        }
        ygVarH0.I0().x(str);
    }

    public static /* synthetic */ void m3(yg ygVar, ni niVar) {
        ygVar.u0.setHint(ni.g(niVar.b()) ? ygVar.U0(dc2.rc) : ygVar.V0(dc2.cc, niVar.e()));
        if (ygVar.z0) {
            ygVar.R3(0, 0);
        }
    }

    public static /* synthetic */ List p3(List list) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i = 0;
        while (i < size) {
            arrayList.add(new ni3((String) list.get(i), i == 0 ? 1 : 3));
            i++;
        }
        return arrayList;
    }

    public final void C3() {
        com.tuyafeng.support.dialog.a aVar = this.A0;
        if (aVar == null) {
            return;
        }
        aVar.p();
        this.A0 = null;
    }

    public final void D3() {
        this.K0.d(F().getResources().getString(dc2.Z) + "_" + U0(dc2.L0) + "_" + ro1.d() + ".html", new ec0.a() { // from class: mg
            @Override // ec0.a
            public final void a(Uri uri, String str) {
                this.a.E3(uri, str);
            }
        });
    }

    public final void E3(Uri uri, String str) {
        if (uri == null) {
            return;
        }
        Z3();
        this.p0.S(q01.l(F(), uri), str);
    }

    public final void F3() {
        this.J0.b(new String[]{"text/html"}, new gc0.a() { // from class: pg
            @Override // gc0.a
            public final void a(Uri uri) {
                yg.k3(this.a, uri);
            }
        });
    }

    public final void G3() {
        nt1 nt1Var = new nt1();
        this.w0 = nt1Var;
        nt1Var.i(new d());
    }

    public final void H3() {
        this.p0.U().g(Y0(), new fx1() { // from class: wf
            @Override // defpackage.fx1
            public final void a(Object obj) {
                yg.X2(this.a, (List) obj);
            }
        });
        this.p0.g0().g(Y0(), new fx1() { // from class: hg
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.r0.setEmpty(((Boolean) obj).booleanValue());
            }
        });
        this.p0.X().g(Y0(), new fx1() { // from class: qg
            @Override // defpackage.fx1
            public final void a(Object obj) {
                yg.m3(this.a, (ni) obj);
            }
        });
        this.p0.W().g(Y0(), new fx1() { // from class: rg
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.W3(((Integer) obj).intValue());
            }
        });
        this.p0.V().g(Y0(), new fx1() { // from class: sg
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.V3((String) obj);
            }
        });
    }

    public final void I3() {
        i iVar = new i(new e());
        this.q0 = iVar;
        iVar.m(this.s0);
        this.v0 = new st1(Collections.EMPTY_LIST);
        dh dhVar = new dh();
        this.x0 = dhVar;
        dhVar.B(new dh.b() { // from class: tg
            @Override // dh.b
            public final boolean a(int i) {
                return this.a.w0.d(i);
            }
        });
        this.x0.q(new gz1() { // from class: ug
            @Override // defpackage.gz1
            public final void a(View view, int i, Object obj) {
                yg.Z2(this.a, view, i, (tf) obj);
            }
        });
        this.x0.r(new hz1() { // from class: vg
            @Override // defpackage.hz1
            public final boolean a(View view, int i, Object obj) {
                return yg.h3(this.a, view, i, (tf) obj);
            }
        });
        this.x0.A(new dh.a() { // from class: wg
            @Override // dh.a
            public final void a(RecyclerView.d0 d0Var) {
                yg.S2(this.a, d0Var);
            }
        });
        this.x0.z(this.p0.d0() != 1 ? 0 : 1);
        this.v0.L(tf.class, this.x0);
        this.s0.setAdapter(this.v0);
        wn0 wn0Var = new wn0(F(), new a());
        this.B0 = wn0Var;
        wn0Var.p(sn3.f(F(), so1.b(F()) ? 48.0f : -48.0f));
        this.B0.o(new b());
        this.s0.n(this.B0);
        this.C0.setOnMenuClickListener(new View.OnClickListener() { // from class: xg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                yg.W2(this.a, view);
            }
        });
        ((ax1) ki2.a(this.u0).G(1L).n(new l20() { // from class: xf
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.p0.f0();
            }
        }).h(100L, TimeUnit.MILLISECONDS).E(j4.b()).N(ji2.a(Y0()))).a(new l20() { // from class: yf
            @Override // defpackage.l20
            public final void accept(Object obj) {
                yg.a3(this.c, (CharSequence) obj);
            }
        }, new qx2());
        this.s0.o(new c());
    }

    @Override // androidx.fragment.app.Fragment
    public void J1() {
        Q3();
        m6.c(this.u0);
        super.J1();
    }

    public final boolean J3() {
        return this.u0.getText().length() > 0;
    }

    public final void K3() {
        Bundle bundleC = xv.d().c("BOOKMARK_CACHE");
        if (bundleC == null) {
            this.p0.i0(null);
            return;
        }
        this.s0.setScrollY(bundleC.getInt("scrollY", 0));
        String string = bundleC.getString("folder", "");
        String string2 = bundleC.getString("query", "");
        if (string2.isEmpty()) {
            this.p0.j0(string);
        } else {
            this.u0.setText(string2);
            this.p0.s0(string2, string);
        }
    }

    public final void L3() {
        x2().I0().z1(au2.x0, this, new v51() { // from class: fg
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                yg.e3(this.a, str, bundle);
            }
        });
        FragmentUtils.j(x2(), au2.class, au2.i3(this.p0.p0(), true));
    }

    public final void M3(String str, String str2) {
        Fragment fragmentH0 = H0() == null ? this : H0();
        fragmentH0.I0().z1(xq0.B0, Y0(), new v51() { // from class: lg
            @Override // defpackage.v51
            public final void a(String str3, Bundle bundle) {
                yg.R2(this.a, str3, bundle);
            }
        });
        FragmentUtils.j(fragmentH0, xq0.class, f53.f(str) ? xq0.l3(null, null, str2, false) : xq0.m3(str, false));
    }

    @Override // hf2.c
    public boolean N() {
        if (this.w0.c()) {
            this.w0.k(false);
            return true;
        }
        if (this.u0.getText().length() > 0) {
            this.u0.setText("");
            this.u0.clearFocus();
            m6.c(this.u0);
            return true;
        }
        if (ni.g(this.p0.p0())) {
            return false;
        }
        ii iiVar = this.p0;
        iiVar.j0(iiVar.o0().d());
        return true;
    }

    public final void N3(String str, String str2) {
        Fragment fragmentH0 = H0() == null ? this : H0();
        fragmentH0.I0().z1(aq0.z0, this, new v51() { // from class: og
            @Override // defpackage.v51
            public final void a(String str3, Bundle bundle) {
                yg.l3(this.a, str3, bundle);
            }
        });
        FragmentUtils.j(fragmentH0, aq0.class, aq0.k3(str, str2, str != null));
    }

    public final void Q3() {
        RecyclerView recyclerView = this.s0;
        if (recyclerView == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        xv.b bVarD = xv.a().e("BOOKMARK_CACHE").f(180).d("folder", this.p0.p0()).d("query", this.u0.getText().toString());
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.s0.getLayoutManager();
        View viewJ = linearLayoutManager.J(0);
        if (viewJ != null) {
            bVarD.b("scrollY", this.s0.getScrollY()).b("position", linearLayoutManager.i0(viewJ)).b("offset", viewJ.getTop());
        }
        bVarD.a();
    }

    public final void R3(int i, int i2) {
        RecyclerView recyclerView = this.s0;
        if (recyclerView == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        ((LinearLayoutManager) this.s0.getLayoutManager()).B2(i, i2);
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        G3();
        I3();
        H3();
        K3();
    }

    public final void S3(boolean z) {
        this.E0.setVisibility(z ? 8 : 0);
        this.D0.setText(z ? dc2.A3 : dc2.c4);
        this.F0.setVisibility(z ? 0 : 8);
        this.G0.setVisibility(z ? 0 : 8);
        this.H0.setVisibility(z ? 0 : 8);
        this.I0.setVisibility(z ? 0 : 8);
    }

    public final void T3(final ni niVar, final View view, int i) {
        com.tuyafeng.support.dialog.a.m(F()).I(Arrays.asList(new ds1(0, U0(dc2.k9), mb2.j1), new ds1(1, U0(dc2.l9), mb2.k1), new ds1(2, U0(dc2.c4), mb2.W), new ds1(3, U0(dc2.r), mb2.o), new ds1(4, U0(dc2.d3), mb2.N, true)), new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: dg
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i2, long j) {
                yg.d3(this.a, niVar, view, view2, i2, j);
            }
        }).p0(view);
    }

    public final void U3(final wi wiVar, final View view, int i) {
        com.tuyafeng.support.dialog.a.m(F()).I(Arrays.asList(new ds1(0, U0(dc2.k9), mb2.j1), new ds1(1, U0(dc2.l9), mb2.k1), new ds1(2, U0(dc2.c4), mb2.W), new ds1(3, U0(dc2.r), mb2.o), new ds1(4, U0(dc2.d3), mb2.N, true), new ds1(5, U0(dc2.z2), mb2.J), new ds1(6, U0(dc2.Vc), mb2.U1)), new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: zf
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i2, long j) {
                yg.Q2(this.a, wiVar, view, view2, i2, j);
            }
        }).p0(view);
    }

    public final void V3(String str) {
        C3();
        if (str == null) {
            ab2.p(F(), dc2.C8, mb2.r2);
        } else if (str.isEmpty()) {
            ab2.p(F(), dc2.M0, mb2.e0);
        } else {
            ab2.m(F(), U0(dc2.P8), V0(dc2.P4, str));
        }
    }

    public void W3(int i) {
        C3();
        if (i > 0) {
            ab2.s(F(), V0(dc2.N0, Integer.valueOf(i)), mb2.E0);
        } else {
            ab2.p(F(), dc2.I0, mb2.r2);
        }
    }

    public final void X3() {
        com.tuyafeng.support.dialog.a aVarM = com.tuyafeng.support.dialog.a.m(F());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ds1(5, U0(dc2.g), mb2.m));
        arrayList.add(new ds1(1, U0(dc2.w8), mb2.r0));
        arrayList.add(new ds1(2, U0(dc2.Cd), mb2.D1));
        if (this.x0.u() == 1) {
            arrayList.add(new ds1(6, U0(dc2.j6), mb2.g0));
        } else {
            arrayList.add(new ds1(7, U0(dc2.Zc), mb2.h0));
        }
        if (ni.g(this.p0.p0())) {
            arrayList.add(new ds1(3, U0(dc2.K6), mb2.E0));
            arrayList.add(new ds1(4, U0(dc2.O4), mb2.e0));
        }
        aVarM.I(arrayList, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: eg
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                yg.i3(this.a, view, i, j);
            }
        });
        aVarM.r0(this.E0);
    }

    public final void Y3() {
        if (v0() == null) {
            return;
        }
        com.tuyafeng.support.dialog.a.m(v0()).j0(new String[]{U0(dc2.Bd), U0(dc2.Ad), U0(dc2.zd)}, this.p0.b0(), new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: ng
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                this.a.p0.t0(i);
            }
        }).r0(this.E0);
    }

    public final void Z3() {
        com.tuyafeng.support.dialog.a aVar = this.A0;
        if (aVar != null) {
            aVar.m0();
            return;
        }
        com.tuyafeng.support.dialog.a aVarW = com.tuyafeng.support.dialog.a.m(F()).f0(dc2.gg).v(false).w(false);
        this.A0 = aVarW;
        aVarW.m0();
    }

    @Override // hf2.c
    public boolean l() {
        return !this.w0.c() && this.u0.getText().length() == 0 && ni.g(this.p0.p0());
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.o0 = (wf2) new k(x2(), sg1.n()).a(wf2.class);
        this.p0 = (ii) new k(this, sg1.n()).a(ii.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        zz zzVar = new zz(F());
        zzVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.s0 = zzVar.c;
        this.u0 = zzVar.n;
        zzVar.setSearchVisible(false);
        this.t0 = zzVar.m;
        se3 se3Var = zzVar.o;
        this.C0 = se3Var;
        this.E0 = se3Var.b(ub2.w1, dc2.m8);
        TextView textViewB = this.C0.b(ub2.z1, dc2.Fc);
        this.F0 = textViewB;
        textViewB.setVisibility(8);
        TextView textViewB2 = this.C0.b(ub2.x1, dc2.o8);
        this.G0 = textViewB2;
        textViewB2.setVisibility(8);
        TextView textViewC = this.C0.c(new ds1(ub2.t1, U0(dc2.d3), true));
        this.H0 = textViewC;
        textViewC.setEnabled(false);
        this.H0.setVisibility(8);
        TextView textViewB3 = this.C0.b(ub2.y1, dc2.a9);
        this.I0 = textViewB3;
        textViewB3.setEnabled(false);
        this.I0.setVisibility(8);
        this.D0 = this.C0.e(ub2.u1, dc2.c4);
        this.r0 = zzVar;
        return zzVar;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements wn0.b {
        public b() {
        }

        @Override // wn0.b
        public void a(boolean z) {
            yg.this.o0.P(!z);
        }

        @Override // wn0.b
        public void b(boolean z) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class e extends i.h {
        public int f;
        public int g;
        public boolean h;

        public e() {
            super(3, 0);
            this.h = false;
        }

        @Override // androidx.recyclerview.widget.i.e
        public void A(RecyclerView.d0 d0Var, int i) {
            super.A(d0Var, i);
            if (i != 0 && d0Var != null) {
                this.h = i == 2;
                int iM = d0Var.m();
                this.f = iM;
                this.g = iM;
                if (this.h) {
                    d0Var.a.setBackgroundColor(s20.b(yg.this.F(), ib2.d));
                }
            }
            if (this.h && i == 0) {
                this.h = false;
                if (this.f != this.g) {
                    yg.this.w0.e(this.f, this.g);
                    yg.this.p0.k0(this.f, this.g);
                }
            }
        }

        @Override // androidx.recyclerview.widget.i.e
        public void c(RecyclerView recyclerView, RecyclerView.d0 d0Var) {
            super.c(recyclerView, d0Var);
            View view = d0Var.a;
            sn3.K(view, s20.e(view.getContext(), mb2.d));
        }

        @Override // androidx.recyclerview.widget.i.e
        public boolean r() {
            return false;
        }

        @Override // androidx.recyclerview.widget.i.e
        public boolean y(RecyclerView recyclerView, RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2) {
            if (yg.this.p0.b0() == 2 || yg.this.J3()) {
                return false;
            }
            int iM = d0Var.m();
            int iM2 = d0Var2.m();
            int iY = yg.this.p0.Y();
            yg ygVar = yg.this;
            if (iM >= iY) {
                if (iM2 < ygVar.p0.Y()) {
                    return false;
                }
            } else if ((!ni.g(ygVar.p0.p0()) && (iM == 0 || iM2 == 0)) || iM2 >= yg.this.p0.Y()) {
                return false;
            }
            yg.this.v0.p(iM, iM2);
            return true;
        }

        @Override // androidx.recyclerview.widget.i.e
        public void z(RecyclerView recyclerView, RecyclerView.d0 d0Var, int i, RecyclerView.d0 d0Var2, int i2, int i3, int i4) {
            super.z(recyclerView, d0Var, i, d0Var2, i2, i3, i4);
            yg.this.p0.l0(i, i2);
            this.g = i2;
        }

        @Override // androidx.recyclerview.widget.i.e
        public void B(RecyclerView.d0 d0Var, int i) {
        }
    }
}
