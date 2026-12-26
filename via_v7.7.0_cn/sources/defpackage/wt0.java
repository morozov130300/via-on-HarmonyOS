package defpackage;

import android.content.ActivityNotFoundException;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wt0 extends ob {
    public lk E0;
    public String F0;
    public TextView G0;
    public EditText H0;
    public EditText I0;
    public ImageView J0;
    public ImageView K0;
    public xc1 L0;
    public iz0 M0;
    public String N0 = null;
    public final x1 O0 = t2(new p73(), new o1() { // from class: bt0
        @Override // defpackage.o1
        public final void a(Object obj) {
            wt0.t3(this.a, (Uri) obj);
        }
    });

    public static /* synthetic */ boolean A3(wt0 wt0Var, View view) {
        wt0Var.D3();
        return true;
    }

    private void F3() {
        nz2 nz2VarK;
        final int i = t0() != null ? t0().getInt("id", -1) : -1;
        if (i >= 0) {
            nz2VarK = nz2.k(new Callable() { // from class: tt0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.c.E0.e(i);
                }
            });
        } else {
            final String string = t0() != null ? t0().getString("url", null) : null;
            if (string == null || string.isEmpty()) {
                this.G0.setText(dc2.r);
                return;
            } else {
                final String string2 = t0().getString("title");
                nz2VarK = nz2.k(new Callable() { // from class: ut0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return wt0.k3(this.c, string, string2);
                    }
                });
            }
        }
        ((c03) nz2VarK.r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: vt0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                wt0.w3(this.c, (xc1) obj);
            }
        }, new c73());
    }

    public static wt0 I3(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("id", i);
        wt0 wt0Var = new wt0();
        wt0Var.D2(bundle);
        return wt0Var;
    }

    public static wt0 J3(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        bundle.putString("title", str2);
        wt0 wt0Var = new wt0();
        wt0Var.D2(bundle);
        return wt0Var;
    }

    private void O3(String str) {
        ab2.s(F(), str, mb2.r2);
    }

    public static /* synthetic */ xc1 k3(wt0 wt0Var, String str, String str2) {
        xc1 xc1VarA = wt0Var.E0.a(str);
        if (xc1VarA != null) {
            return xc1VarA;
        }
        xc1 xc1Var = new xc1();
        xc1Var.o(str2);
        xc1Var.q(str);
        return xc1Var;
    }

    public static /* synthetic */ void m3(wt0 wt0Var, m22 m22Var) {
        wt0Var.K0.setVisibility(m22Var.a == Boolean.FALSE ? 0 : 8);
        wt0Var.J0.setImageDrawable((Drawable) m22Var.b);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003b  */
    public static /* synthetic */ m22 n3(wt0 wt0Var, String str) {
        Drawable drawableK;
        Drawable drawableP;
        boolean z;
        int iF = sn3.f(wt0Var.F(), 42.0f);
        int iC = (int) (((wt0Var.M0.c() / 100.0f) * iF) / 2.0f);
        if (str == null || str.isEmpty()) {
            drawableK = null;
        } else {
            File file = new File(str);
            if (file.isFile()) {
                drawableK = if3.k(file.getParent(), file.getName(), iF, iF, iC);
            } else {
                drawableK = null;
            }
        }
        if (drawableK == null) {
            z = true;
            drawableP = if3.p(wt0Var.F(), iC << 1);
        } else {
            drawableP = drawableK;
            z = false;
        }
        return new m22(Boolean.valueOf(z), drawableP);
    }

    public static /* synthetic */ void o3(wt0 wt0Var, m22 m22Var) {
        wt0Var.K0.setVisibility(m22Var.a == Boolean.FALSE ? 0 : 8);
        wt0Var.J0.setImageDrawable((Drawable) m22Var.b);
    }

    public static /* synthetic */ void s3(wt0 wt0Var, View view) {
        if (wt0Var.K0.getVisibility() == 8) {
            wt0Var.L3();
        }
    }

    public static /* synthetic */ void t3(final wt0 wt0Var, Uri uri) {
        wt0Var.getClass();
        if (uri == null) {
            return;
        }
        ((c03) nz2.l(uri).m(new n71() { // from class: ht0
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                wt0 wt0Var2 = this.c;
                return f12.f(t11.b(wt0Var2.F(), (Uri) obj, new File(wt0Var2.F0, "cache.png")));
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(wt0Var.Y0()))).a(new l20() { // from class: it0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                wt0.z3(this.c, (f12) obj);
            }
        }, new c73());
    }

    public static /* synthetic */ m22 u3(wt0 wt0Var, String str) {
        Drawable drawableP;
        boolean z;
        int iF = sn3.f(wt0Var.F(), 42.0f);
        int iC = (int) (((wt0Var.M0.c() / 100.0f) * iF) / 2.0f);
        Drawable drawableJ = if3.j(wt0Var.F0, str, iF, iF, iC);
        if (drawableJ == null) {
            z = true;
            drawableP = if3.p(wt0Var.F(), iC << 1);
        } else {
            drawableP = drawableJ;
            z = false;
        }
        return new m22(Boolean.valueOf(z), drawableP);
    }

    public static /* synthetic */ Integer v3(wt0 wt0Var, xc1 xc1Var) {
        String str;
        int iD = wt0Var.E0.d(xc1Var);
        if (iD > 0 && (str = wt0Var.N0) != null) {
            boolean zIsEmpty = str.isEmpty();
            String str2 = wt0Var.F0;
            if (zIsEmpty) {
                if3.e(str2, xc1Var.g());
            } else {
                if3.a(str2, wt0Var.N0, xc1Var.g());
            }
            wt0Var.N0 = null;
        }
        return Integer.valueOf(iD);
    }

    public static /* synthetic */ void w3(wt0 wt0Var, xc1 xc1Var) {
        wt0Var.L0 = xc1Var;
        if (xc1Var.c() > 0) {
            wt0Var.y2().findViewById(ub2.V1).setVisibility(0);
        } else {
            wt0Var.G0.setText(dc2.i);
        }
        wt0Var.H0.setText(xc1Var.e());
        wt0Var.I0.setText(xc1Var.g());
        wt0Var.H3(xc1Var.g());
    }

    public static /* synthetic */ void y3(wt0 wt0Var, Integer num) {
        wt0Var.getClass();
        if (num.intValue() >= 0) {
            wt0Var.E3(false);
        } else {
            wt0Var.P3();
        }
    }

    public static /* synthetic */ void z3(wt0 wt0Var, f12 f12Var) {
        wt0Var.getClass();
        if (f12Var.d()) {
            xh3.e().m(true);
            wt0Var.N0 = (String) f12Var.b();
            wt0Var.G3((String) f12Var.b());
        }
    }

    public final void C3() {
        final int iC = this.L0.c();
        N3(false);
        g00.g(new h1() { // from class: et0
            @Override // defpackage.h1
            public final void run() {
                this.a.E0.c(iC);
            }
        }).j(tk2.c()).h(j4.b()).b(new h1() { // from class: ft0
            @Override // defpackage.h1
            public final void run() {
                this.a.E3(true);
            }
        }, new gt0(this));
    }

    public final void D3() {
        G3("");
        this.N0 = "";
    }

    public final void E3(boolean z) {
        xh3.e().m(true);
        if (d1()) {
            if (z) {
                ab2.s(F(), V0(dc2.l7, this.L0.e()), mb2.N);
            } else {
                ab2.p(F(), dc2.s, mb2.o);
            }
            I0().y1("fav_result", Bundle.EMPTY);
            U2();
        }
    }

    public final void G3(final String str) {
        if (this.M0.f()) {
            return;
        }
        ((c03) nz2.k(new Callable() { // from class: ct0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return wt0.n3(this.c, str);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: dt0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                wt0.m3(this.c, (m22) obj);
            }
        }, new c73());
    }

    public final void H3(String str) {
        if (this.M0.f()) {
            return;
        }
        ((c03) nz2.l(str).m(new n71() { // from class: lt0
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return wt0.u3(this.c, (String) obj);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: nt0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                wt0.o3(this.c, (m22) obj);
            }
        }, new c73());
    }

    public final void K3(Throwable th) {
        he3.e(th);
        P3();
    }

    public final void L3() {
        if (this.L0 == null) {
            return;
        }
        try {
            this.O0.a(null);
        } catch (ActivityNotFoundException e) {
            he3.e(e);
        }
    }

    public final void M3() {
        String string = this.H0.getText().toString();
        if (TextUtils.isEmpty(string)) {
            sn3.T(this.H0);
            O3(V0(dc2.j7, this.H0.getHint()));
            return;
        }
        String strTrim = this.I0.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            sn3.T(this.I0);
            O3(V0(dc2.j7, this.I0.getHint()));
            return;
        }
        String strX = sj3.a.x(strTrim, sg1.j().U0());
        this.L0.o(string);
        this.L0.q(strX);
        N3(false);
        nz2.l(this.L0).m(new n71() { // from class: jt0
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return wt0.v3(this.c, (xc1) obj);
            }
        }).r(tk2.c()).n(j4.b()).a(new l20() { // from class: kt0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                wt0.y3(this.c, (Integer) obj);
            }
        }, new gt0(this));
    }

    public final void N3(boolean z) {
        y2().findViewById(ub2.X1).setEnabled(z);
        y2().findViewById(ub2.V1).setEnabled(z);
    }

    public final void P3() {
        if (X0() == null) {
            return;
        }
        N3(true);
        O3(U0(dc2.x9));
    }

    @Override // defpackage.ob, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        od3.f(view);
        view.findViewById(ub2.X1).setOnClickListener(new View.OnClickListener() { // from class: mt0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.M3();
            }
        });
        view.findViewById(ub2.T1).setOnClickListener(new View.OnClickListener() { // from class: ot0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.T2();
            }
        });
        view.findViewById(ub2.V1).setOnClickListener(new View.OnClickListener() { // from class: pt0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.C3();
            }
        });
        this.G0 = (TextView) view.findViewById(ub2.w2);
        this.H0 = (EditText) view.findViewById(ub2.B);
        this.I0 = (EditText) view.findViewById(ub2.C);
        ImageView imageView = (ImageView) view.findViewById(ub2.j0);
        this.K0 = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: qt0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.D3();
            }
        });
        ImageView imageView2 = (ImageView) view.findViewById(ub2.o0);
        this.J0 = imageView2;
        imageView2.setOnLongClickListener(new View.OnLongClickListener() { // from class: rt0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return wt0.A3(this.a, view2);
            }
        });
        this.J0.setOnClickListener(new View.OnClickListener() { // from class: st0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                wt0.s3(this.a, view2);
            }
        });
        if (this.M0.f()) {
            this.K0.setVisibility(8);
            this.J0.setVisibility(8);
        }
        this.E0 = sg1.f();
        this.L0 = new xc1();
        F3();
    }

    @Override // defpackage.ob, defpackage.gj0, androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.M0 = sg1.j().Q2();
        this.F0 = if3.m(F());
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(yb2.c, viewGroup, false);
    }
}
