package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class tc1 extends Fragment implements hf2.c {
    public wn0 B0;
    public tm1 C0;
    public rm1 D0;
    public Drawable F0;
    public zz o0;
    public RecyclerView p0;
    public TextView q0;
    public EditText r0;
    public se3 s0;
    public TextView t0;
    public TextView u0;
    public TextView v0;
    public TextView w0;
    public st1 x0;
    public wf2 y0;
    public final nt2 z0 = new nt2();
    public final nt1 A0 = new nt1();
    public boolean E0 = false;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xu2 {
        public a(nt1 nt1Var) {
            super(nt1Var);
        }

        @Override // defpackage.bv2
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public void y(mz2 mz2Var, xc1 xc1Var) {
            cz0.e(mz2Var.Q(xu2.o), xc1Var.g(), tc1.this.F0);
            mz2Var.Y(xu2.p, f53.j(xc1Var.e(), 256));
            mz2Var.Y(xu2.q, pi3.a.e(xc1Var.g()));
        }

        @Override // defpackage.hi1
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public void o(mz2 mz2Var) {
            cz0.g(mz2Var.Q(xu2.o));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements vn0 {
        public b() {
        }

        @Override // defpackage.vn0
        public boolean a(int i) {
            return tc1.this.A0.d(i);
        }

        @Override // defpackage.vn0
        public void b(int i, boolean z) {
            if (tc1.this.A0.j(i, z)) {
                tc1.this.x0.n(i, Boolean.valueOf(z));
            }
        }

        @Override // defpackage.vn0
        public boolean c(int i) {
            return tc1.this.A0.c();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements nt1.a {
        public d() {
        }

        @Override // nt1.a
        public void a(int i) {
            tc1.this.u0.setText(i > 0 && tc1.this.x0.g() == i ? dc2.k3 : dc2.Fc);
            tc1.this.v0.setEnabled(i > 0);
            TextView textView = tc1.this.v0;
            tc1 tc1Var = tc1.this;
            textView.setText(i == 0 ? tc1Var.U0(dc2.d3) : tc1Var.V0(dc2.g3, Integer.valueOf(i)));
        }

        @Override // nt1.a
        public void b(boolean z) {
            tc1.this.x0.l();
            tc1.this.s3(z);
            if (z) {
                a(tc1.this.A0.a());
            }
        }
    }

    public static /* synthetic */ void S2(tc1 tc1Var, List list, int i, int[] iArr) {
        if (tc1Var.y0.t.e() == list && list.size() == i) {
            tc1Var.n3(iArr);
        }
    }

    public static /* synthetic */ long T2(xc1 xc1Var) {
        return xc1Var.f() * 1000;
    }

    public static /* synthetic */ void U2(tc1 tc1Var, CharSequence charSequence) {
        if (tc1Var.E0) {
            tc1Var.y0.O(charSequence.toString());
            tc1Var.A0.k(false);
        }
    }

    public static /* synthetic */ void V2(tc1 tc1Var, int i, View view, int i2, long j) {
        tc1Var.getClass();
        if (i == -1) {
            return;
        }
        if (i2 == 0 || i2 == 1) {
            tc1Var.y0.J(i, i2 == 1 ? 1 : 2);
            return;
        }
        if (i2 == 2) {
            tc1Var.q3(i);
        } else if (i2 == 3) {
            ab2.a(tc1Var.F(), tc1Var.y0.E(i));
        } else {
            if (i2 != 4) {
                return;
            }
            rh1.k(tc1Var.F(), tc1Var.y0.E(i));
        }
    }

    public static /* synthetic */ void W2(tc1 tc1Var, List list) {
        RecyclerView recyclerView;
        tc1Var.getClass();
        boolean zIsEmpty = list.isEmpty();
        if (tc1Var.r0.getText().length() == 0) {
            boolean z = !zIsEmpty;
            tc1Var.t0.setEnabled(z);
            tc1Var.w0.setEnabled(z);
        }
        tc1Var.o0.setSearchVisible(tc1Var.r0.length() > 0 || !zIsEmpty);
        tc1Var.o0.setEmpty(zIsEmpty);
        if (tc1Var.A0.a() > 0) {
            List listH = tc1Var.x0.H();
            for (int i : tc1Var.A0.b(false)) {
                if (i >= list.size() || i >= listH.size() || ((xc1) listH.get(i)).c() != ((xc1) list.get(i)).c()) {
                    tc1Var.A0.n();
                    break;
                }
            }
        }
        tc1Var.z0.g(list, new pt2() { // from class: sc1
            @Override // defpackage.pt2
            public final long a(Object obj) {
                return tc1.T2((xc1) obj);
            }
        });
        tc1Var.x0.M(list);
        tc1Var.x0.l();
        if (tc1Var.A0.c()) {
            tc1Var.u0.setText(tc1Var.A0.a() == list.size() ? dc2.k3 : dc2.Fc);
        }
        if (tc1Var.E0) {
            return;
        }
        tc1Var.E0 = true;
        Bundle bundleC = xv.d().c("HISTORY_CACHE");
        if (bundleC == null || (recyclerView = tc1Var.p0) == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        ((LinearLayoutManager) tc1Var.p0.getLayoutManager()).B2(bundleC.getInt("position", 0), bundleC.getInt("offset", 0));
    }

    public static /* synthetic */ void X2(final tc1 tc1Var, final List list) {
        tc1Var.getClass();
        final ArrayList arrayList = new ArrayList();
        Object[] objArr = {tc1Var.U0(dc2.y7), tc1Var.U0(dc2.Ce), tc1Var.U0(dc2.De), tc1Var.U0(dc2.z7), tc1Var.U0(dc2.O)};
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            if (((Integer) ((m22) list.get(i2)).b).intValue() != 0 && ((Integer) ((m22) list.get(i2)).b).intValue() != i) {
                Integer num = (Integer) ((m22) list.get(i2)).b;
                int iIntValue = num.intValue();
                arrayList.add(new ds1(i2, tc1Var.V0(dc2.j3, objArr[i2], num)));
                i = iIntValue;
            }
        }
        Collections.reverse(arrayList);
        com.tuyafeng.support.dialog.a.m(tc1Var.F()).I(arrayList, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: ic1
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i3, long j) {
                tc1.c3(this.a, arrayList, list, view, i3, j);
            }
        }).r0(tc1Var.t0);
    }

    public static /* synthetic */ boolean Y2(final tc1 tc1Var, View view, final int i, xc1 xc1Var) {
        if (tc1Var.A0.c()) {
            tc1Var.B0.n(true, i);
            return true;
        }
        com.tuyafeng.support.dialog.a.m(view.getContext()).I(Arrays.asList(new ds1(0, tc1Var.U0(dc2.k9), mb2.j1), new ds1(1, tc1Var.U0(dc2.l9), mb2.k1), new ds1(2, tc1Var.U0(dc2.d3), mb2.N, true), new ds1(3, tc1Var.U0(dc2.z2), mb2.J), new ds1(4, tc1Var.U0(dc2.Vc), mb2.U1)), new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: rc1
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i2, long j) {
                tc1.V2(this.a, i, view2, i2, j);
            }
        }).p0(view);
        return true;
    }

    public static /* synthetic */ void Z2(tc1 tc1Var, View view, int i, xc1 xc1Var) {
        if (!tc1Var.A0.c()) {
            tc1Var.y0.J(i, 0);
        } else {
            tc1Var.A0.h(i);
            tc1Var.x0.n(i, Boolean.valueOf(tc1Var.A0.d(i)));
        }
    }

    public static /* synthetic */ void b3(tc1 tc1Var) {
        tc1Var.D0.I(0);
        tc1Var.y0.H();
    }

    public static /* synthetic */ void c3(final tc1 tc1Var, List list, List list2, View view, int i, long j) {
        tc1Var.getClass();
        String str = ((ds1) list.get(i)).b;
        int i2 = (int) j;
        final long jLongValue = ((Long) ((m22) list2.get(i2)).a).longValue();
        final boolean zEquals = ((Integer) ((m22) list2.get(i2)).b).equals(((m22) list2.get(list2.size() - 1)).b);
        com.tuyafeng.support.dialog.a.m(tc1Var.F()).l0(str).P(tc1Var.V0(dc2.o6, str)).K(Collections.singletonList(new ds1(0, tc1Var.U0(dc2.k1), true)), true, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: jc1
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i3, long j2) {
                this.a.y0.C(jLongValue, zEquals);
            }
        }, null).r0(tc1Var.t0);
    }

    public static /* synthetic */ void d3(final tc1 tc1Var, View view) {
        int iG;
        if (view == tc1Var.t0) {
            tc1Var.m3(view);
            return;
        }
        if (view == tc1Var.v0) {
            mj0.f(view, tc1Var.A0, new m20() { // from class: fc1
                @Override // defpackage.m20
                public final void accept(Object obj) {
                    this.a.n3((int[]) obj);
                }
            });
            return;
        }
        if (view == tc1Var.w0) {
            nt1 nt1Var = tc1Var.A0;
            nt1Var.k(!nt1Var.c());
        } else {
            if (view != tc1Var.u0 || (iG = tc1Var.x0.g()) == 0) {
                return;
            }
            int iA = tc1Var.A0.a();
            nt1 nt1Var2 = tc1Var.A0;
            if (iG == iA) {
                nt1Var2.l(0, iG);
            } else {
                nt1Var2.f(0, iG);
            }
            tc1Var.x0.q(0, iG);
        }
    }

    public static /* synthetic */ void e3(tc1 tc1Var, Boolean bool) {
        tc1Var.C0.e(bool.booleanValue() ? 1 : 2);
        tc1Var.D0.I(bool.booleanValue() ? 1 : 2);
    }

    private void o3() {
        this.A0.i(new d());
    }

    private void r3() {
        RecyclerView recyclerView = this.p0;
        if (recyclerView == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        xv.b bVarD = xv.a().e("HISTORY_CACHE").f(180).d("query", this.r0.getText().toString());
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.p0.getLayoutManager();
        View viewJ = linearLayoutManager.J(0);
        if (viewJ != null) {
            bVarD.b("scrollY", this.p0.getScrollY()).b("position", linearLayoutManager.i0(viewJ)).b("offset", viewJ.getTop());
        }
        bVarD.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s3(boolean z) {
        this.w0.setText(z ? dc2.A3 : dc2.c4);
        this.u0.setVisibility(z ? 0 : 8);
        this.v0.setVisibility(z ? 0 : 8);
        this.t0.setVisibility(z ? 8 : 0);
    }

    @Override // androidx.fragment.app.Fragment
    public void J1() {
        r3();
        m6.c(this.r0);
        super.J1();
    }

    @Override // hf2.c
    public boolean N() {
        if (this.A0.c()) {
            this.A0.k(false);
            return true;
        }
        if (this.r0.getText().length() <= 0) {
            return false;
        }
        this.r0.setText("");
        this.r0.clearFocus();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        o3();
        Drawable drawableB = i33.b(F(), mb2.B0);
        this.F0 = drawableB;
        bo0.b(drawableB, e00.a(view.getContext(), fb2.j));
        ce3.f(this.q0);
        this.p0.setLayoutManager(new LinearLayoutManager(view.getContext()));
        this.p0.setItemAnimator(new androidx.recyclerview.widget.d());
        this.x0 = new st1(new ArrayList());
        a aVar = new a(this.A0);
        this.x0.L(xc1.class, aVar);
        rm1 rm1Var = new rm1(this.x0);
        this.D0 = rm1Var;
        this.p0.setAdapter(rm1Var);
        aVar.q(new gz1() { // from class: ec1
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                tc1.Z2(this.a, view2, i, (xc1) obj);
            }
        });
        aVar.r(new hz1() { // from class: kc1
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return tc1.Y2(this.a, view2, i, (xc1) obj);
            }
        });
        ((ax1) ki2.a(this.r0).G(1L).n(new l20() { // from class: lc1
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.y0.G();
            }
        }).h(100L, TimeUnit.MILLISECONDS).E(j4.b()).N(ji2.a(Y0()))).a(new l20() { // from class: mc1
            @Override // defpackage.l20
            public final void accept(Object obj) {
                tc1.U2(this.c, (CharSequence) obj);
            }
        }, new qx2());
        this.s0.setOnMenuClickListener(new View.OnClickListener() { // from class: nc1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                tc1.d3(this.a, view2);
            }
        });
        wn0 wn0Var = new wn0(F(), new b());
        this.B0 = wn0Var;
        wn0Var.p(sn3.f(F(), so1.b(F()) ? 48.0f : -48.0f));
        this.B0.o(new c());
        this.p0.n(this.B0);
        this.y0.t.g(Y0(), new fx1() { // from class: oc1
            @Override // defpackage.fx1
            public final void a(Object obj) {
                tc1.W2(this.a, (List) obj);
            }
        });
        tm1 tm1Var = new tm1();
        this.C0 = tm1Var;
        tm1Var.d(new tm1.a() { // from class: pc1
            @Override // tm1.a
            public final void a() {
                tc1.b3(this.a);
            }
        });
        this.p0.o(this.C0);
        this.y0.x.g(Y0(), new fx1() { // from class: qc1
            @Override // defpackage.fx1
            public final void a(Object obj) {
                tc1.e3(this.a, (Boolean) obj);
            }
        });
        p3(view);
    }

    @Override // hf2.c
    public boolean l() {
        return !this.A0.c() && this.r0.getText().length() == 0;
    }

    public final void m3(View view) {
        int length = this.r0.getText().length();
        wf2 wf2Var = this.y0;
        if (length <= 0) {
            ((c03) wf2Var.A().t(ji2.a(Y0()))).a(new l20() { // from class: hc1
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    tc1.X2(this.c, (List) obj);
                }
            }, new c73());
            return;
        }
        final List list = (List) wf2Var.t.e();
        if (list == null || list.isEmpty()) {
            return;
        }
        final int size = list.size();
        final int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = (size - 1) - i;
        }
        mj0.g(view.getContext(), O0().getQuantityString(bc2.a, size, Integer.valueOf(size)), dc2.d3, new Runnable() { // from class: gc1
            @Override // java.lang.Runnable
            public final void run() {
                tc1.S2(this.c, list, size, iArr);
            }
        }).r0(view);
    }

    public final void n3(int[] iArr) {
        if (this.y0.M(iArr, this.r0.getText().length() > 0)) {
            for (int i : iArr) {
                this.x0.u(i);
                this.z0.f(i);
            }
        }
        this.A0.k(false);
    }

    public final void p3(View view) {
        Bundle bundleC = xv.d().c("HISTORY_CACHE");
        if (bundleC == null) {
            this.y0.H();
            return;
        }
        this.p0.setScrollY(bundleC.getInt("scrollY", 0));
        String string = bundleC.getString("query", "");
        if (string.isEmpty()) {
            this.y0.I(Math.max(120, bundleC.getInt("position") + 20));
        } else {
            this.r0.setText(string);
            this.y0.O(string);
        }
    }

    public final void q3(int i) {
        if (this.y0.N(i) == null) {
            return;
        }
        ot2 ot2VarC = this.z0.c(i);
        this.z0.f(i);
        this.x0.u(i);
        if (ot2VarC.c()) {
            this.x0.n(i - 1, 1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.y0 = (wf2) new k(x2(), sg1.n()).a(wf2.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        zz zzVar = new zz(F());
        zzVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        RecyclerView recyclerView = zzVar.c;
        this.p0 = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.z0.h(new og0(F()));
        Context contextF = F();
        nt2 nt2Var = this.z0;
        Objects.requireNonNull(nt2Var);
        qt2 qt2Var = new qt2(contextF, new in0(nt2Var));
        qt2Var.n(e00.a(F(), fb2.b));
        this.p0.k(qt2Var);
        this.p0.n(qt2Var);
        this.q0 = zzVar.m;
        this.r0 = zzVar.n;
        zzVar.setSearchVisible(false);
        se3 se3Var = zzVar.o;
        this.s0 = se3Var;
        this.w0 = se3Var.e(ub2.u1, dc2.c4);
        TextView textViewC = this.s0.c(new ds1(ub2.r1, U0(dc2.k1), true));
        this.t0 = textViewC;
        textViewC.setEnabled(false);
        TextView textViewB = this.s0.b(ub2.z1, dc2.Fc);
        this.u0 = textViewB;
        textViewB.setVisibility(8);
        TextView textViewC2 = this.s0.c(new ds1(ub2.t1, U0(dc2.d3), true));
        this.v0 = textViewC2;
        textViewC2.setEnabled(false);
        this.v0.setVisibility(8);
        this.o0 = zzVar;
        return zzVar;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements wn0.b {
        public c() {
        }

        @Override // wn0.b
        public void a(boolean z) {
            tc1.this.y0.P(!z);
        }

        @Override // wn0.b
        public void b(boolean z) {
        }
    }
}
