package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.transition.ChangeBounds;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class fb3 extends lb implements oz1 {
    public boolean A0;
    public st1 s0;
    public RecyclerView t0;
    public FrameLayout u0;
    public c w0;
    public i z0;
    public int v0 = 500;
    public List x0 = new ArrayList();
    public int y0 = -1;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends i.h {
        public a(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.recyclerview.widget.i.e
        public void A(RecyclerView.d0 d0Var, int i) {
            super.A(d0Var, i);
            if (i == 2 && d0Var != null && fb3.this.v0() != null) {
                d0Var.a.setBackgroundColor(s20.b(fb3.this.F(), ib2.d));
            } else if (i == 0) {
                fb3.this.A0 = false;
            }
        }

        @Override // androidx.recyclerview.widget.i.e
        public void B(RecyclerView.d0 d0Var, int i) {
            int iM = d0Var.m();
            if (fb3.this.w0 != null) {
                fb3.this.w0.e(iM);
            }
        }

        @Override // androidx.recyclerview.widget.i.e
        public void c(RecyclerView recyclerView, RecyclerView.d0 d0Var) {
            super.c(recyclerView, d0Var);
            if (fb3.this.v0() != null) {
                sn3.K(d0Var.a, s20.e(fb3.this.F(), mb2.d));
            }
        }

        @Override // androidx.recyclerview.widget.i.e
        public boolean r() {
            return false;
        }

        @Override // androidx.recyclerview.widget.i.e
        public boolean y(RecyclerView recyclerView, RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2) {
            return fb3.this.w0 != null && fb3.this.w0.f(d0Var.m(), d0Var2.m());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface c {
        void a(int i);

        void b(int i, int i2);

        void c(oz1 oz1Var);

        void d();

        void e(int i);

        boolean f(int i, int i2);

        void g(oz1 oz1Var);

        void h(int i);

        void i();
    }

    public static /* synthetic */ void X2(fb3 fb3Var, String str, int i, View view, int i2, long j) {
        int i3 = (int) j;
        switch (i3) {
            case 1:
            case 2:
            case 3:
            case 4:
                c cVar = fb3Var.w0;
                if (cVar != null) {
                    cVar.b(i, i3);
                }
                break;
            case 5:
                ab2.a(fb3Var.F(), str);
                break;
            case 6:
                c cVar2 = fb3Var.w0;
                if (cVar2 != null) {
                    cVar2.a(i);
                }
                break;
            default:
                fb3Var.getClass();
                break;
        }
    }

    public static /* synthetic */ void Y2(fb3 fb3Var, View view) {
        c cVar = fb3Var.w0;
        if (cVar != null) {
            cVar.d();
        }
    }

    public static /* synthetic */ void Z2(fb3 fb3Var) {
        fb3Var.t0.q1(fb3Var.y0);
        fb3Var.j3(fb3Var.y0);
    }

    public static /* synthetic */ boolean a3(fb3 fb3Var, View view, int i, d5 d5Var) {
        if (fb3Var.A0) {
            return true;
        }
        fb3Var.m3(view, d5Var, i);
        return true;
    }

    public static /* synthetic */ void b3(fb3 fb3Var, RecyclerView.d0 d0Var) {
        if (fb3Var.x0.size() < 2) {
            return;
        }
        fb3Var.A0 = true;
        fb3Var.z0.H(d0Var);
    }

    public static /* synthetic */ void c3(fb3 fb3Var, View view, int i, d5 d5Var) {
        c cVar = fb3Var.w0;
        if (cVar != null) {
            cVar.h(i);
        }
    }

    public static /* synthetic */ boolean d3(fb3 fb3Var, View view) {
        c cVar = fb3Var.w0;
        if (cVar == null) {
            return true;
        }
        cVar.i();
        return true;
    }

    public static /* synthetic */ void e3(fb3 fb3Var, int i) {
        c cVar = fb3Var.w0;
        if (cVar != null) {
            cVar.e(i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void A1() {
        c cVar = this.w0;
        if (cVar != null) {
            cVar.g(this);
            this.w0 = null;
        }
        super.A1();
    }

    @Override // defpackage.oz1
    public void D(int i, int i2, int i3) {
        this.y0 = i3;
        st1 st1Var = this.s0;
        if (st1Var != null) {
            st1Var.p(i, i2);
        }
    }

    @Override // defpackage.oz1
    public void E(int i) {
        st1 st1Var = this.s0;
        if (st1Var == null) {
            return;
        }
        int i2 = this.y0;
        if (i < i2) {
            this.y0 = i2 - 1;
        }
        st1Var.u(i);
        n3();
    }

    @Override // defpackage.oz1
    public void R(int i, int i2) {
        this.y0 = i2;
    }

    @Override // defpackage.lb, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.s0 = new st1(this.x0);
        ha3 ha3Var = new ha3();
        ha3Var.q(new gz1() { // from class: xa3
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                fb3.c3(this.a, view2, i, (d5) obj);
            }
        });
        ha3Var.r(new hz1() { // from class: ya3
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return fb3.a3(this.a, view2, i, (d5) obj);
            }
        });
        ha3Var.z(new ha3.b() { // from class: za3
            @Override // ha3.b
            public final void a(int i) {
                fb3.e3(this.a, i);
            }
        });
        ha3Var.A(new ha3.c() { // from class: ab3
            @Override // ha3.c
            public final void a(RecyclerView.d0 d0Var) {
                fb3.b3(this.a, d0Var);
            }
        });
        this.s0.L(d5.class, ha3Var);
        this.t0.setAdapter(this.s0);
        int i = this.y0;
        if (i < 0 || i >= this.x0.size()) {
            return;
        }
        this.t0.q1(this.y0);
        j3(this.y0);
    }

    @Override // defpackage.lb
    public CharSequence S2() {
        return U0(dc2.pe);
    }

    @Override // defpackage.lb
    public View T2(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z = (this.p0 & 80) == 80;
        FrameLayout frameLayout = new FrameLayout(F());
        this.u0 = frameLayout;
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, h3()));
        RecyclerView recyclerView = new RecyclerView(F());
        this.t0 = recyclerView;
        recyclerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 80));
        this.t0.setId(ub2.h1);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(F());
        linearLayoutManager.E2(z);
        this.t0.setLayoutManager(linearLayoutManager);
        ce3.e(this.t0);
        this.t0.setHasFixedSize(true);
        d dVar = new d();
        dVar.A(100L);
        dVar.w(100L);
        dVar.z(180L);
        dVar.x(100L);
        this.t0.setItemAnimator(dVar);
        i iVar = new i(new a(3, 48));
        this.z0 = iVar;
        iVar.m(this.t0);
        ImageView imageView = new ImageView(F());
        int iD = s20.d(F(), kb2.G);
        sn3.P(imageView, iD, iD);
        imageView.setBackground(s20.e(F(), mb2.d));
        imageView.setId(ub2.c);
        imageView.setContentDescription(F().getString(dc2.y8));
        imageView.setImageDrawable(e00.f(i33.a(F(), mb2.l), e00.a(F(), fb2.j)));
        imageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: bb3
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return fb3.d3(this.a, view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: cb3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                fb3.Y2(this.a, view);
            }
        });
        ze zeVar = new ze(F());
        zeVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        sn3.P(zeVar, 0, s20.d(F(), kb2.t));
        zeVar.setOrientation(1);
        this.u0.addView(this.t0);
        zeVar.addView(this.u0);
        zeVar.addView(imageView, -1, s20.d(F(), kb2.H));
        return zeVar;
    }

    @Override // defpackage.lb
    public void U2() {
        int i;
        RecyclerView recyclerView = this.t0;
        if (recyclerView == null || (i = this.y0) < 0) {
            super.U2();
        } else {
            recyclerView.q1(i);
            j3(this.y0);
        }
    }

    public final int h3() {
        int iD = s20.d(F(), kb2.I);
        int iD2 = s20.d(F(), kb2.b);
        return Math.min(iD * this.x0.size(), Math.max(0, (this.v0 - iD2) - (s20.d(F(), kb2.t) * 2)));
    }

    public void i3(int i) {
        st1 st1Var = this.s0;
        if (st1Var != null) {
            st1Var.m(i);
        }
    }

    public final void j3(int i) {
        sn3.I(this.t0, i);
    }

    public void k3(c cVar) {
        c cVar2 = this.w0;
        if (cVar2 != null) {
            cVar2.g(this);
        }
        if (cVar != null) {
            cVar.c(this);
        }
        this.w0 = cVar;
    }

    public void l3(List list, int i) {
        this.x0 = list;
        if (i < 0 || i >= list.size()) {
            i = -1;
        }
        this.y0 = i;
        st1 st1Var = this.s0;
        if (st1Var != null) {
            st1Var.M(list);
            this.s0.l();
        }
        RecyclerView recyclerView = this.t0;
        if (recyclerView != null) {
            recyclerView.post(new Runnable() { // from class: eb3
                @Override // java.lang.Runnable
                public final void run() {
                    fb3.Z2(this.c);
                }
            });
        }
    }

    public final void m3(View view, d5 d5Var, final int i) {
        int iG = this.s0.g();
        final String url = d5Var.getUrl();
        ArrayList arrayList = new ArrayList();
        if (iG > 1) {
            arrayList.add(new ds1(4, U0(dc2.B1), mb2.E, true));
            arrayList.add(new ds1(1, U0(dc2.C1), mb2.F, true));
        }
        if (i != 0 && i != iG - 1) {
            arrayList.add(new ds1(3, U0(dc2.H1), mb2.t1, true));
            arrayList.add(new ds1(2, U0(dc2.E1), mb2.e1, true));
        }
        sj3 sj3Var = sj3.a;
        if (sj3Var.u(url)) {
            arrayList.add(new ds1(6, U0(dc2.b4), mb2.K));
        }
        if (!sj3Var.m(url)) {
            arrayList.add(new ds1(5, U0(dc2.z2), mb2.J));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        com.tuyafeng.support.dialog.a.m(F()).I(arrayList, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: db3
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view2, int i2, long j) {
                fb3.X2(this.a, url, i, view2, i2, j);
            }
        }).p0(view);
    }

    public final void n3() {
        ViewGroup.LayoutParams layoutParams = this.u0.getLayoutParams();
        int iH3 = h3();
        if (iH3 >= layoutParams.height) {
            return;
        }
        if (this.t0.isLaidOut()) {
            ViewGroup viewGroup = (ViewGroup) y2();
            ViewGroup viewGroup2 = (ViewGroup) this.u0.getParent();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.addTarget(this.u0);
            changeBounds.addTarget(this.t0);
            changeBounds.addTarget(viewGroup2.findViewById(ub2.c));
            changeBounds.addTarget(viewGroup2);
            RecyclerView.l itemAnimator = this.t0.getItemAnimator();
            changeBounds.setStartDelay(itemAnimator.o());
            changeBounds.setDuration(itemAnimator.n());
            if ((this.p0 & 80) == 80) {
                RecyclerView recyclerView = this.t0;
                ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
                if (layoutParams2.height == -1) {
                    layoutParams2.height = recyclerView.getHeight();
                    recyclerView.setLayoutParams(layoutParams2);
                } else {
                    changeBounds.setStartDelay(0L);
                }
                changeBounds.addListener(new b(layoutParams, layoutParams2, recyclerView));
            }
            TransitionManager.beginDelayedTransition(viewGroup, changeBounds);
        }
        layoutParams.height = iH3;
        this.u0.setLayoutParams(layoutParams);
    }

    @Override // defpackage.lb, androidx.fragment.app.Fragment
    public void q1(Context context) {
        super.q1(context);
        Bundle bundleT0 = t0();
        if (bundleT0 == null || bundleT0.isEmpty()) {
            return;
        }
        this.v0 = bundleT0.getInt("max_height", this.v0);
    }

    @Override // defpackage.oz1
    public void x(d5 d5Var, int i) {
        st1 st1Var = this.s0;
        if (st1Var == null || i < 0) {
            return;
        }
        st1Var.n(i, d5Var);
    }

    @Override // defpackage.oz1
    public void y(d5 d5Var, int i) {
        st1 st1Var = this.s0;
        if (st1Var == null) {
            return;
        }
        st1Var.o(i);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements Transition.TransitionListener {
        public int a;
        public final /* synthetic */ ViewGroup.LayoutParams b;
        public final /* synthetic */ ViewGroup.LayoutParams c;
        public final /* synthetic */ RecyclerView d;

        public b(ViewGroup.LayoutParams layoutParams, ViewGroup.LayoutParams layoutParams2, RecyclerView recyclerView) {
            this.b = layoutParams;
            this.c = layoutParams2;
            this.d = recyclerView;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            if (this.b.height == this.a) {
                ViewGroup.LayoutParams layoutParams = this.c;
                layoutParams.height = -1;
                this.d.setLayoutParams(layoutParams);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            this.a = this.b.height;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }
    }
}
