package defpackage;

import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tuyafeng.support.utils.FragmentUtils;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class f50 extends pb {
    public static final int u0 = sn3.j();
    public static final int v0 = sn3.j();
    public k60 o0;
    public sq1 p0;
    public pe3 q0;
    public TextView r0;
    public String s0;
    public CharSequence t0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends ez1 {
        public final /* synthetic */ LinearLayout b;

        public a(LinearLayout linearLayout) {
            this.b = linearLayout;
        }

        @Override // defpackage.ez1
        public void a(View view) {
            sn3.J(this.b);
        }
    }

    public static /* synthetic */ m22 Q2(f50 f50Var, String str) {
        String strTrim;
        Spanned spannedB;
        z40 z40VarO = f50Var.o0.o(str);
        if (z40VarO == null || z40VarO.b() == null || z40VarO.b().isEmpty()) {
            strTrim = null;
            spannedB = null;
        } else {
            if (z40VarO.f() == null || z40VarO.f().isEmpty()) {
                strTrim = z40VarO.b().trim();
            } else {
                strTrim = "> " + z40VarO.f().trim().replace("\n", "\n> ") + "\n\n" + z40VarO.b().trim();
            }
            spannedB = f50Var.p0.b(strTrim);
        }
        return m22.a(strTrim, spannedB);
    }

    public static /* synthetic */ void S2(f50 f50Var, m22 m22Var) {
        f50Var.getClass();
        Object obj = m22Var.a;
        if (obj == null) {
            f50Var.r0.setText(f50Var.U0(dc2.i4));
            return;
        }
        f50Var.s0 = (String) obj;
        f50Var.t0 = (CharSequence) m22Var.b;
        f50Var.X2(true);
    }

    private void V2(final String str) {
        ((c03) nz2.k(new Callable() { // from class: d50
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f50.Q2(this.c, str);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: e50
            @Override // defpackage.l20
            public final void accept(Object obj) {
                f50.S2(this.c, (m22) obj);
            }
        }, new qx2());
    }

    public static Bundle W2(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        return bundle;
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        String string = t0() == null ? null : t0().getString("id");
        if (string == null) {
            this.r0.setText(U0(dc2.i4));
            return;
        }
        this.o0 = sg1.e();
        this.p0 = sg1.h();
        V2(string);
    }

    public final void X2(boolean z) {
        this.r0.setText(z ? this.t0 : this.s0);
        this.q0.p(u0, !z);
        this.q0.p(v0, z);
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(F());
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setBackgroundColor(e00.a(F(), fb2.c));
        linearLayout.setOrientation(1);
        pe3 pe3Var = new pe3(F());
        this.q0 = pe3Var;
        pe3Var.setOnClickListener(new a(linearLayout));
        this.q0.setTitle(U0(dc2.Y7));
        this.q0.r(mb2.u, dc2.W5, new View.OnClickListener() { // from class: a50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.I0().c1();
            }
        });
        this.q0.g(new ds1(u0, U0(dc2.U7)), new View.OnClickListener() { // from class: b50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.X2(true);
            }
        });
        this.q0.g(new ds1(v0, U0(dc2.Ba)), new View.OnClickListener() { // from class: c50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.X2(false);
            }
        });
        this.q0.setMenusVisible(false);
        linearLayout.addView(this.q0, -1, -2);
        ScrollView scrollView = new ScrollView(F());
        ce3.g(scrollView);
        scrollView.setFillViewport(true);
        this.r0 = new TextView(F());
        int iF = sn3.f(F(), 16.0f);
        sn3.P(this.r0, iF, iF);
        od3.m(this.r0, xd3.w(F()));
        od3.l(this.r0);
        this.r0.setTextIsSelectable(true);
        this.r0.setMovementMethod(la3.a());
        od3.d(this.r0);
        scrollView.addView(this.r0, -1, -2);
        linearLayout.addView(scrollView, -1, -1);
        r73 r73Var = new r73(F());
        r73Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        r73Var.p(linearLayout);
        r73Var.setEdgeSize(-2);
        r73Var.setScrollThresholdSize(sn3.f(F(), 200.0f));
        r73Var.n(new b());
        return r73Var;
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements r73.a {
        public b() {
        }

        @Override // r73.a
        public void a(int i, float f) {
            if (f < 1.0f || f50.this.e1()) {
                return;
            }
            f50.this.I0().e1();
        }

        @Override // r73.a
        public boolean b(int i) {
            return !FragmentUtils.e(f50.this);
        }

        @Override // r73.a
        public void c(int i) {
        }
    }
}
