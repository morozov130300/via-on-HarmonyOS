package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.k;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class sz0 extends pb {
    public zz0 o0;
    public lk p0;
    public List q0;
    public st1 r0;
    public RecyclerView s0;
    public yt0 t0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends i.h {
        public int f;
        public int g;
        public boolean h;

        public a(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.recyclerview.widget.i.e
        public void A(RecyclerView.d0 d0Var, int i) {
            super.A(d0Var, i);
            if (i != 0 && d0Var != null) {
                this.h = i == 2;
                int iK = d0Var.k();
                this.f = iK;
                this.g = iK;
            }
            if (this.h && i == 0) {
                this.h = false;
                if (this.f != this.g) {
                    xh3.e().m(true);
                    l7.b(new Runnable() { // from class: rz0
                        @Override // java.lang.Runnable
                        public final void run() {
                            sz0.a aVar = this.c;
                            sz0.this.p0.u(aVar.f, aVar.g);
                        }
                    });
                }
            }
        }

        @Override // androidx.recyclerview.widget.i.e
        public void B(RecyclerView.d0 d0Var, int i) {
            sz0.this.f3(d0Var.k());
        }

        @Override // androidx.recyclerview.widget.i.e
        public boolean y(RecyclerView recyclerView, RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2) {
            sz0.this.r0.p(d0Var.k(), d0Var2.k());
            return true;
        }

        @Override // androidx.recyclerview.widget.i.e
        public void z(RecyclerView recyclerView, RecyclerView.d0 d0Var, int i, RecyclerView.d0 d0Var2, int i2, int i3, int i4) {
            super.z(recyclerView, d0Var, i, d0Var2, i2, i3, i4);
            sz0.this.q0.add(i2, (xc1) sz0.this.q0.remove(i));
            this.g = i2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends RecyclerView {
        public final /* synthetic */ float T0;
        public final /* synthetic */ int U0;
        public final /* synthetic */ int V0;
        public final /* synthetic */ GridLayoutManager W0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, float f, int i, int i2, GridLayoutManager gridLayoutManager) {
            super(context);
            this.T0 = f;
            this.U0 = i;
            this.V0 = i2;
            this.W0 = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        public void onMeasure(int i, int i2) {
            int size = View.MeasureSpec.getSize(i);
            if (size != getMeasuredWidth()) {
                float fMin = (Math.min(Math.round(size / this.T0), 600) * 0.9f) - 24.0f;
                int iMax = Math.max(1, (int) ((18.0f + fMin) / (this.U0 + 18)));
                int iMax2 = Math.max(0, (size - (Math.round(fMin * this.T0) + (this.V0 * 2))) / 2);
                setPadding(iMax2, 0, iMax2, 0);
                this.W0.e3(iMax);
                z0();
            }
            super.onMeasure(i, i2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends RecyclerView.n {
        public final /* synthetic */ GridLayoutManager a;
        public final /* synthetic */ int b;

        public c(GridLayoutManager gridLayoutManager, int i) {
            this.a = gridLayoutManager;
            this.b = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void g(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            int iI0 = recyclerView.i0(view);
            if (iI0 == -1) {
                return;
            }
            int iX2 = this.a.X2();
            int iMax = Math.max(0, (((this.a.p0() - recyclerView.getPaddingLeft()) - recyclerView.getPaddingRight()) / iX2) - this.b);
            int iRound = iX2 == 1 ? 0 : Math.round((iMax * (iI0 % iX2)) / (iX2 - 1));
            if (recyclerView.getLayoutDirection() == 1) {
                iRound = iMax - iRound;
            }
            rect.set(iRound, 0, iMax - iRound, 0);
        }
    }

    public static /* synthetic */ List Q2(Throwable th) {
        he3.e(th);
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ void T2(sz0 sz0Var, xc1 xc1Var, int i, View view) {
        long jD = sz0Var.p0.d(xc1Var);
        if (jD <= 0 || sz0Var.e1()) {
            return;
        }
        xc1Var.m((int) jD);
        sz0Var.q0.add(i, xc1Var);
        sz0Var.r0.o(i);
    }

    public static /* synthetic */ void V2(sz0 sz0Var, List list) {
        sz0Var.q0.clear();
        sz0Var.q0.addAll(list);
        sz0Var.s0.setAdapter(sz0Var.r0);
    }

    private void e3() {
        ((c03) nz2.k(new Callable() { // from class: oz0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.c.p0.h();
            }
        }).o(new n71() { // from class: pz0
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return sz0.Q2((Throwable) obj);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: qz0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                sz0.V2(this.c, (List) obj);
            }
        }, new c73());
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        od3.f(view);
        this.r0 = new st1(this.q0);
        this.t0.q(new gz1() { // from class: kz0
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                sz0 sz0Var = this.a;
                sz0Var.o0.k((xc1) sz0Var.q0.get(i));
            }
        });
        this.t0.w(new yt0.a() { // from class: lz0
            @Override // yt0.a
            public final void a(View view2, int i) {
                this.a.f3(i);
            }
        });
        this.r0.L(xc1.class, this.t0);
        d dVar = new d();
        dVar.x(100L);
        this.s0.setItemAnimator(dVar);
        new i(new a(51, 0)).m(this.s0);
        this.o0.i.g(Y0(), new fx1() { // from class: mz0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.g3((xc1) obj);
            }
        });
        e3();
    }

    public final RecyclerView c3(int i) {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(F(), 1);
        float f = O0().getDisplayMetrics().density;
        int iF = sn3.f(F(), 9.0f);
        int iRound = Math.round(i * f) + (iF * 2);
        b bVar = new b(F(), f, i, iF, gridLayoutManager);
        bVar.setLayoutManager(gridLayoutManager);
        bVar.k(new c(gridLayoutManager, iRound));
        return bVar;
    }

    public int d3() {
        int iG = 0;
        if (this.s0.getAdapter() == null || this.s0.s0()) {
            return 0;
        }
        if (this.s0.getChildCount() > 0) {
            int iX2 = ((GridLayoutManager) this.s0.getLayoutManager()).X2();
            iG = (((this.r0.g() + iX2) - 1) / iX2) * this.s0.getChildAt(0).getHeight();
        }
        return this.s0.getTop() + iG;
    }

    public final void f3(final int i) {
        List list = this.q0;
        if (list == null || i < 0 || i >= list.size()) {
            return;
        }
        xc1 xc1Var = (xc1) this.q0.remove(i);
        final xc1 xc1Var2 = new xc1(xc1Var.g(), xc1Var.e(), xc1Var.b(), xc1Var.d(), xc1Var.f(), xc1Var.a());
        xc1Var2.k(xc1Var.a());
        xc1Var2.p(xc1Var.f());
        this.r0.u(i);
        this.p0.c(xc1Var.c());
        xh3.e().m(true);
        new q61.b(F()).l(((yz0) x2()).c3()).k(V0(dc2.l7, xc1Var.e())).h(mb2.N).c(dc2.jf, new View.OnClickListener() { // from class: nz0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                sz0.T2(this.a, xc1Var2, i, view);
            }
        }).a().q();
    }

    public final void g3(xc1 xc1Var) {
        if (xc1Var == null) {
            return;
        }
        int size = this.q0.size() - 1;
        while (true) {
            if (size < 0) {
                size = -1;
                break;
            } else if (((xc1) this.q0.get(size)).c() == xc1Var.c()) {
                break;
            } else {
                size--;
            }
        }
        if (size >= 0) {
            this.q0.set(size, xc1Var);
            this.r0.m(size);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.p0 = sg1.f();
        this.q0 = new ArrayList();
        if (H0() != null) {
            this.o0 = (zz0) new k(H0()).a(zz0.class);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RelativeLayout relativeLayout = new RelativeLayout(F());
        relativeLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        TextView textView = new TextView(F());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, s20.d(F(), kb2.K));
        layoutParams.addRule(14);
        textView.setId(ub2.H);
        textView.setText(dc2.O7);
        textView.setGravity(17);
        textView.setTextColor(xd3.u(F()));
        textView.setTextSize(0, xd3.x(F()));
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        ce3.r(textView);
        TextView textView2 = new TextView(F());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(6, textView.getId());
        layoutParams2.addRule(8, textView.getId());
        layoutParams2.addRule(21);
        sn3.P(textView2, sn3.f(F(), 16.0f), 0);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: jz0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.o0.j(true);
            }
        });
        textView2.setText(dc2.A3);
        textView2.setGravity(17);
        textView2.setTextColor(xd3.m(F()));
        textView2.setTextSize(0, xd3.w(F()));
        ce3.r(textView2);
        yt0 yt0Var = new yt0(if3.m(F()), sg1.j().Q2(), F().getResources());
        this.t0 = yt0Var;
        this.s0 = c3(yt0Var.t());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams3.addRule(3, textView.getId());
        ce3.e(this.s0);
        ce3.g(this.s0);
        relativeLayout.addView(textView, layoutParams);
        relativeLayout.addView(textView2, layoutParams2);
        relativeLayout.addView(this.s0, layoutParams3);
        return relativeLayout;
    }
}
