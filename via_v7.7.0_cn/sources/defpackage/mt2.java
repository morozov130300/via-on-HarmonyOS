package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class mt2 extends ag2 {
    public r82 u0;
    public st1 v0;
    public List w0 = new ArrayList();
    public i x0;
    public wn0 y0;
    public wr2 z0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements vn0 {
        public a() {
        }

        @Override // defpackage.vn0
        public boolean a(int i) {
            if (i < 2) {
                return false;
            }
            return ((at2) mt2.this.v0.H().get(i)).d();
        }

        @Override // defpackage.vn0
        public void b(int i, boolean z) {
            if (i < 2) {
                return;
            }
            at2 at2Var = (at2) mt2.this.v0.H().get(i);
            if (at2Var.d() == z || !TextUtils.isEmpty(at2Var.b())) {
                return;
            }
            at2Var.f(z);
            mt2.this.v0.n(i, Boolean.valueOf(z));
        }

        @Override // defpackage.vn0
        public boolean c(int i) {
            return i >= 2;
        }
    }

    public static /* synthetic */ boolean c3(mt2 mt2Var, View view, int i, at2 at2Var) {
        mt2Var.y0.n(true, i);
        return true;
    }

    public static /* synthetic */ void e3(mt2 mt2Var, List list) {
        mt2Var.w0.clear();
        mt2Var.w0.addAll(list);
        mt2Var.p3(mt2Var.m3());
    }

    public static /* synthetic */ void f3(mt2 mt2Var, View view, int i, u73 u73Var) {
        mt2Var.getClass();
        if (u73Var.d() == 1) {
            m5 m5VarU = mt2Var.u0.u();
            m5VarU.J(true ^ u73Var.j());
            mt2Var.u0.N1(m5VarU);
            mt2Var.p3(mt2Var.m3());
        }
    }

    public static /* synthetic */ void g3(mt2 mt2Var, View view, int i, at2 at2Var) {
        mt2Var.getClass();
        if (TextUtils.isEmpty(at2Var.b())) {
            at2Var.f(!at2Var.d());
            mt2Var.v0.m(i);
            mt2Var.q3();
        }
    }

    private List m3() {
        ArrayList arrayList = new ArrayList();
        boolean zR = this.u0.u().r();
        arrayList.add(new u73(1, U0(dc2.m4), zR));
        this.z0.b(this.u0.y1());
        Collections.sort(this.w0, this.z0);
        int iC1 = this.u0.C1();
        int[] iArrP = f53.p(f53.m(this.u0.x()), ',');
        arrayList.add(new l82(U0(dc2.qc)));
        for (rw2 rw2Var : this.w0) {
            arrayList.add(new at2(rw2Var.d(), rw2Var.g(), iC1 == rw2Var.d() ? U0(dc2.c3) : "", iC1 == rw2Var.d() || !y6.b(iArrP, rw2Var.d()), !zR));
        }
        return arrayList;
    }

    public static List n3(Context context) {
        ex2 ex2Var = new ex2(context, mt2.class, dc2.Qc, dc2.wc, dc2.Dc);
        ex2Var.b(1, dc2.m4, new String[0]);
        return ex2Var.f();
    }

    private void o3() {
        ((c03) nz2.k(new Callable() { // from class: kt2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return hs2.e(this.c.F());
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: lt2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                mt2.e3(this.c, (List) obj);
            }
        }, new qx2());
    }

    private void p3(List list) {
        st1 st1Var = this.v0;
        if (st1Var == null) {
            return;
        }
        e.C0016e c0016eB = e.b(new bt2(st1Var.H(), list));
        this.v0.M(list);
        c0016eB.c(this.v0);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.u0 = sg1.j();
        this.z0 = new wr2();
        this.t0.setLayoutManager(new LinearLayoutManager(F()));
        this.t0.setItemAnimator(new d());
        i iVar = new i(new c());
        this.x0 = iVar;
        iVar.m(this.t0);
        this.v0 = new st1(Collections.EMPTY_LIST);
        w73 w73Var = new w73();
        w73Var.q(new gz1() { // from class: gt2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                mt2.f3(this.a, view2, i, (u73) obj);
            }
        });
        this.v0.L(u73.class, w73Var);
        this.v0.L(l82.class, new m82());
        et2 et2Var = new et2();
        et2Var.q(new gz1() { // from class: ht2
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                mt2.g3(this.a, view2, i, (at2) obj);
            }
        });
        et2Var.r(new hz1() { // from class: it2
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return mt2.c3(this.a, view2, i, (at2) obj);
            }
        });
        et2Var.w(new et2.a() { // from class: jt2
            @Override // et2.a
            public final void a(RecyclerView.d0 d0Var) {
                this.a.x0.H(d0Var);
            }
        });
        this.v0.L(at2.class, et2Var);
        this.t0.setAdapter(this.v0);
        SettingsSearchLocator.b(this, this.t0);
        wn0 wn0Var = new wn0(F(), new a());
        this.y0 = wn0Var;
        wn0Var.p(sn3.f(F(), so1.b(F()) ? 48.0f : -48.0f));
        this.y0.o(new b());
        this.t0.n(this.y0);
        o3();
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.b(pe3Var, U0(dc2.Dc));
    }

    public final void q3() {
        StringBuilder sb = new StringBuilder();
        for (Object obj : this.v0.H()) {
            if (obj instanceof at2) {
                at2 at2Var = (at2) obj;
                int iA = at2Var.a();
                if (!at2Var.d()) {
                    if (sb.length() > 0) {
                        sb.append(',');
                    }
                    sb.append(iA);
                }
            }
        }
        this.u0.K0(sb.toString());
    }

    public final void r3(boolean z) {
        r73 r73Var = (r73) y2().findViewById(sn3.a);
        if (r73Var != null) {
            r73Var.setGestureEnabled(z);
        }
    }

    public final void s3() {
        StringBuilder sb = new StringBuilder();
        for (Object obj : this.v0.H()) {
            if (obj instanceof at2) {
                int iA = ((at2) obj).a();
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(iA);
            }
        }
        this.u0.X1(sb.toString());
        he3.a("update order: %s", sb);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements wn0.b {
        public b() {
        }

        @Override // wn0.b
        public void a(boolean z) {
            mt2.this.r3(!z);
            if (z) {
                return;
            }
            mt2.this.q3();
        }

        @Override // wn0.b
        public void b(boolean z) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends i.h {
        public boolean f;

        public c() {
            super(3, 0);
            this.f = false;
        }

        @Override // androidx.recyclerview.widget.i.e
        public void A(RecyclerView.d0 d0Var, int i) {
            super.A(d0Var, i);
            if (i == 2 && d0Var != null) {
                d0Var.a.setBackgroundColor(s20.b(mt2.this.F(), ib2.d));
            }
            if (this.f && i == 0) {
                this.f = false;
                mt2.this.s3();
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
            int iM = d0Var.m();
            int iM2 = d0Var2.m();
            if (iM == iM2 || iM < 2 || iM2 < 2) {
                return false;
            }
            mt2.this.v0.p(iM, iM2);
            return true;
        }

        @Override // androidx.recyclerview.widget.i.e
        public void z(RecyclerView recyclerView, RecyclerView.d0 d0Var, int i, RecyclerView.d0 d0Var2, int i2, int i3, int i4) {
            super.z(recyclerView, d0Var, i, d0Var2, i2, i3, i4);
            List listH = mt2.this.v0.H();
            listH.add(i2, listH.remove(i));
            this.f = true;
        }

        @Override // androidx.recyclerview.widget.i.e
        public void B(RecyclerView.d0 d0Var, int i) {
        }
    }
}
