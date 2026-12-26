package defpackage;

import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.k;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class t70 extends pb {
    public x40 o0;
    public RecyclerView p0;
    public TextView q0;
    public st1 r0;
    public boolean s0 = true;
    public nt1 t0;
    public wn0 u0;
    public TextView v0;
    public ImageView w0;
    public ImageView x0;
    public ImageView y0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements nt1.a {
        public a() {
        }

        @Override // nt1.a
        public void a(int i) {
            t70.this.v0.setText(String.valueOf(i));
        }

        @Override // nt1.a
        public void b(boolean z) {
            t70 t70Var = t70.this;
            if (z) {
                t70Var.o0.F0();
                a(t70.this.t0.a());
            } else {
                t70Var.r0.r(0, t70.this.r0.g(), Boolean.FALSE);
                t70.this.v0.setText(dc2.ze);
            }
            t70.this.o0.D0(!z);
            t70.this.x0.setVisibility(z ? 8 : 0);
            t70.this.w0.setVisibility(z ? 0 : 8);
            sn3.h((ViewGroup) t70.this.v0.getParent(), true);
            t70 t70Var2 = t70.this;
            t70.this.y0.setImageDrawable(z ? i33.a(t70Var2.F(), mb2.N) : i33.a(t70Var2.F(), mb2.l));
            t70.this.y0.setContentDescription(t70.this.U0(z ? dc2.d3 : dc2.z8));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements vn0 {
        public b() {
        }

        @Override // defpackage.vn0
        public boolean a(int i) {
            return t70.this.t0.d(i);
        }

        @Override // defpackage.vn0
        public void b(int i, boolean z) {
            if (t70.this.t0.j(i, z)) {
                t70.this.r0.n(i, Boolean.valueOf(z));
            }
        }

        @Override // defpackage.vn0
        public boolean c(int i) {
            return t70.this.t0.c();
        }
    }

    public static /* synthetic */ void Q2(t70 t70Var, List list) {
        t70Var.k3(t70Var.h3(list));
        t70Var.p0.setVisibility(list.isEmpty() ? 8 : 0);
        t70Var.q0.setVisibility(list.isEmpty() ? 0 : 8);
        if (t70Var.s0) {
            t70Var.s0 = false;
            t70Var.p0.q1(0);
        }
    }

    public static /* synthetic */ boolean R2(t70 t70Var, int i) {
        return t70Var.t0.c() && t70Var.t0.d(i);
    }

    public static /* synthetic */ void S2(t70 t70Var, String[] strArr) {
        t70Var.t0.k(false);
        t70Var.o0.O(strArr);
    }

    public static /* synthetic */ void T2(t70 t70Var, Integer num) {
        t70Var.getClass();
        if (num.intValue() != 0) {
            return;
        }
        if (t70Var.t0.c()) {
            t70Var.t0.k(false);
        } else {
            t70Var.o0.K();
        }
    }

    public static /* synthetic */ void W2(t70 t70Var, View view) {
        if (t70Var.t0.c()) {
            t70Var.i3();
        } else {
            t70Var.o0.t0(null);
            t70Var.o0.y0(1);
        }
    }

    public static /* synthetic */ void X2(t70 t70Var, View view, int i, g70 g70Var) {
        if (!t70Var.t0.c()) {
            t70Var.o0.t0(g70Var.c());
            t70Var.o0.y0(1);
            return;
        }
        t70Var.t0.h(i);
        if (t70Var.t0.a() == 0) {
            t70Var.t0.k(false);
        } else {
            t70Var.r0.n(i, Boolean.valueOf(t70Var.t0.d(i)));
        }
    }

    public static /* synthetic */ boolean Y2(t70 t70Var, View view, int i, g70 g70Var) {
        if (!t70Var.t0.c()) {
            t70Var.t0.k(true);
        }
        t70Var.u0.n(true, i);
        return true;
    }

    private List h3(List list) {
        return new ArrayList(list);
    }

    private void j3() {
        this.o0.k0().g(Y0(), new fx1() { // from class: p70
            @Override // defpackage.fx1
            public final void a(Object obj) {
                t70.Q2(this.a, (List) obj);
            }
        });
        this.o0.i0().g(Y0(), new fx1() { // from class: q70
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.s0 = true;
            }
        });
        this.o0.T().g(Y0(), new fx1() { // from class: r70
            @Override // defpackage.fx1
            public final void a(Object obj) {
                t70.T2(this.a, (Integer) obj);
            }
        });
    }

    private void k3(List list) {
        e.C0016e c0016eB = e.b(new h70(this.r0.H(), list));
        this.r0.M(list);
        c0016eB.c(this.r0);
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        if (this.s0) {
            this.o0.w0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        nt1 nt1Var = new nt1();
        this.t0 = nt1Var;
        nt1Var.i(new a());
        wn0 wn0Var = new wn0(F(), new b());
        this.u0 = wn0Var;
        wn0Var.p(sn3.f(F(), so1.b(F()) ? -48.0f : 48.0f));
        this.p0.n(this.u0);
        this.p0.setLayoutManager(new LinearLayoutManager(F()));
        this.p0.setItemAnimator(new d());
        ce3.e(this.p0);
        ce3.i(this.p0);
        this.r0 = new st1(Collections.EMPTY_LIST);
        i70 i70Var = new i70();
        i70Var.w(new i70.a() { // from class: j70
            @Override // i70.a
            public final boolean a(int i) {
                return t70.R2(this.a, i);
            }
        });
        i70Var.q(new gz1() { // from class: k70
            @Override // defpackage.gz1
            public final void a(View view2, int i, Object obj) {
                t70.X2(this.a, view2, i, (g70) obj);
            }
        });
        i70Var.r(new hz1() { // from class: l70
            @Override // defpackage.hz1
            public final boolean a(View view2, int i, Object obj) {
                return t70.Y2(this.a, view2, i, (g70) obj);
            }
        });
        this.r0.L(g70.class, i70Var);
        this.p0.setAdapter(this.r0);
        j3();
    }

    public final void i3() {
        int[] iArrB = this.t0.b(true);
        if (iArrB.length == 0) {
            return;
        }
        int length = iArrB.length;
        final String[] strArr = new String[length];
        for (int i = 0; i < iArrB.length; i++) {
            strArr[i] = ((g70) this.r0.H().get(iArrB[i])).c();
        }
        mj0.g(this.y0.getContext(), length == 1 ? V0(dc2.h3, f53.n(((g70) this.r0.H().get(iArrB[0])).d(), U0(dc2.rf))) : O0().getQuantityString(bc2.a, length, Integer.valueOf(length)), dc2.d3, new Runnable() { // from class: s70
            @Override // java.lang.Runnable
            public final void run() {
                t70.S2(this.c, strArr);
            }
        }).r0(this.y0);
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.o0 = (x40) new k(x2(), sg1.n()).a(x40.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(F());
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        int iD = s20.d(F(), kb2.e);
        int iD2 = s20.d(F(), kb2.d);
        int iD3 = s20.d(F(), kb2.c);
        LinearLayout linearLayout2 = new LinearLayout(F());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = sn3.f(F(), 7.0f);
        linearLayout2.setLayoutParams(layoutParams);
        linearLayout2.setOrientation(0);
        this.w0 = new ImageView(F());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iD, iD2);
        layoutParams2.setMarginStart(sn3.f(F(), 3.0f));
        this.w0.setLayoutParams(layoutParams2);
        sn3.P(this.w0, iD3, iD3);
        this.w0.setBackgroundResource(mb2.c);
        this.w0.setContentDescription(U0(dc2.U0));
        ce3.n(this.w0);
        this.w0.setImageDrawable(i33.a(F(), mb2.F));
        this.w0.setOnClickListener(new View.OnClickListener() { // from class: m70
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.t0.k(false);
            }
        });
        this.w0.setVisibility(8);
        this.v0 = new TextView(F());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams3.gravity = 16;
        layoutParams3.setMarginStart(sn3.f(F(), 16.0f));
        this.v0.setLayoutParams(layoutParams3);
        od3.l(this.v0);
        od3.m(this.v0, xd3.x(F()));
        this.v0.setSingleLine();
        this.v0.setText(dc2.ze);
        this.v0.setEllipsize(TextUtils.TruncateAt.END);
        this.v0.setTypeface(Typeface.DEFAULT_BOLD);
        od3.d(this.v0);
        this.x0 = new ImageView(F());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(iD, iD2);
        layoutParams4.setMarginEnd(sn3.f(F(), 3.0f));
        this.x0.setLayoutParams(layoutParams4);
        sn3.P(this.x0, iD3, iD3);
        this.x0.setBackgroundResource(mb2.c);
        this.x0.setContentDescription(U0(dc2.M));
        ce3.n(this.x0);
        this.x0.setImageDrawable(i33.a(F(), mb2.R1));
        this.x0.setOnClickListener(new View.OnClickListener() { // from class: n70
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.o0.L(1);
            }
        });
        this.y0 = new ImageView(F());
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(iD, iD2);
        layoutParams5.setMarginEnd(sn3.f(F(), 3.0f));
        this.y0.setLayoutParams(layoutParams5);
        sn3.P(this.y0, iD3, iD3);
        this.y0.setBackgroundResource(mb2.c);
        this.y0.setContentDescription(U0(dc2.W5));
        ce3.n(this.y0);
        this.y0.setImageDrawable(i33.a(F(), mb2.l));
        this.y0.setOnClickListener(new View.OnClickListener() { // from class: o70
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t70.W2(this.a, view);
            }
        });
        this.p0 = new xy0(F());
        TextView textViewB = ce3.b(F());
        this.q0 = textViewB;
        od3.d(textViewB);
        this.q0.setVisibility(8);
        linearLayout2.addView(this.w0);
        linearLayout2.addView(this.v0);
        linearLayout2.addView(this.x0);
        linearLayout2.addView(this.y0);
        linearLayout.addView(linearLayout2);
        linearLayout.addView(this.q0);
        linearLayout.addView(this.p0, -1, -1);
        return linearLayout;
    }
}
