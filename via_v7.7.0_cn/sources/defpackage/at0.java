package defpackage;

import android.content.ActivityNotFoundException;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.lifecycle.k;
import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class at0 extends pb {
    public zz0 o0;
    public lk p0;
    public iz0 q0;
    public String r0;
    public EditText s0;
    public EditText t0;
    public ImageView u0;
    public xc1 v0;
    public ImageView w0;
    public long y0;
    public String x0 = null;
    public final x1 z0 = t2(new p73(), new o1() { // from class: ms0
        @Override // defpackage.o1
        public final void a(Object obj) {
            at0.V2(this.a, (Uri) obj);
        }
    });

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public a() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            at0.this.k3();
        }
    }

    public static /* synthetic */ void Q2(at0 at0Var, f12 f12Var) {
        at0Var.getClass();
        if (f12Var.d()) {
            at0Var.x0 = (String) f12Var.b();
            at0Var.h3((String) f12Var.b());
        }
    }

    public static /* synthetic */ m22 U2(at0 at0Var, String str) {
        boolean z;
        int iF = sn3.f(at0Var.F(), 42.0f);
        int iC = (int) (((at0Var.q0.c() / 100.0f) * iF) / 2.0f);
        Drawable drawableJ = if3.j(at0Var.r0, str, iF, iF, iC);
        if (drawableJ == null) {
            drawableJ = if3.p(at0Var.F(), iC * 2);
            z = true;
        } else {
            z = false;
        }
        return new m22(Boolean.valueOf(z), drawableJ);
    }

    public static /* synthetic */ void V2(final at0 at0Var, Uri uri) {
        at0Var.getClass();
        if (uri == null) {
            return;
        }
        ((c03) nz2.l(uri).m(new n71() { // from class: ws0
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                at0 at0Var2 = this.c;
                return f12.f(t11.b(at0Var2.F(), (Uri) obj, new File(at0Var2.r0, "cache.png")));
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(at0Var.Y0()))).a(new l20() { // from class: xs0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                at0.Q2(this.c, (f12) obj);
            }
        }, new c73());
    }

    public static /* synthetic */ void W2(at0 at0Var, View view) {
        if (at0Var.w0.getVisibility() == 8) {
            at0Var.j3();
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003b  */
    public static /* synthetic */ m22 X2(at0 at0Var, String str) {
        Drawable drawableK;
        Drawable drawableP;
        boolean z;
        int iF = sn3.f(at0Var.F(), 42.0f);
        int iC = (int) (((at0Var.q0.c() / 100.0f) * iF) / 2.0f);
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
            drawableP = if3.p(at0Var.F(), iC << 1);
        } else {
            drawableP = drawableK;
            z = false;
        }
        return new m22(Boolean.valueOf(z), drawableP);
    }

    public static /* synthetic */ void Y2(at0 at0Var, Integer num) {
        at0Var.getClass();
        if (num.intValue() < 0) {
            at0Var.m3(at0Var.U0(dc2.x9));
        } else {
            xh3.e().m(true);
            at0Var.o0.l(at0Var.v0);
        }
    }

    public static /* synthetic */ boolean Z2(at0 at0Var, View view) {
        at0Var.f3();
        return true;
    }

    public static /* synthetic */ Integer a3(at0 at0Var, xc1 xc1Var) {
        String str;
        int iD = at0Var.p0.d(xc1Var);
        if (iD > 0 && (str = at0Var.x0) != null) {
            boolean zIsEmpty = str.isEmpty();
            String str2 = at0Var.r0;
            if (zIsEmpty) {
                if3.e(str2, xc1Var.g());
            } else {
                if3.a(str2, at0Var.x0, xc1Var.g());
            }
            at0Var.x0 = null;
        }
        return Integer.valueOf(iD);
    }

    public static /* synthetic */ void b3(at0 at0Var, m22 m22Var) {
        at0Var.w0.setVisibility(m22Var.a == Boolean.FALSE ? 0 : 8);
        at0Var.u0.setImageDrawable((Drawable) m22Var.b);
    }

    public static /* synthetic */ void c3(at0 at0Var, m22 m22Var) {
        at0Var.w0.setVisibility(m22Var.a == Boolean.FALSE ? 0 : 8);
        at0Var.u0.setImageDrawable((Drawable) m22Var.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f3() {
        h3("");
        this.x0 = "";
    }

    private void h3(final String str) {
        if (this.q0.f()) {
            return;
        }
        ((c03) nz2.k(new Callable() { // from class: ns0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return at0.X2(this.c, str);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: os0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                at0.b3(this.c, (m22) obj);
            }
        }, new c73());
    }

    private void i3(String str) {
        if (this.q0.f()) {
            return;
        }
        ((c03) nz2.l(str).m(new n71() { // from class: ys0
            @Override // defpackage.n71
            public final Object apply(Object obj) {
                return at0.U2(this.c, (String) obj);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: zs0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                at0.c3(this.c, (m22) obj);
            }
        }, new c73());
    }

    private void j3() {
        if (this.v0 == null) {
            return;
        }
        try {
            this.z0.a(null);
        } catch (ActivityNotFoundException e) {
            he3.e(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k3() {
        if (SystemClock.elapsedRealtime() - this.y0 < 300) {
            return;
        }
        this.y0 = SystemClock.elapsedRealtime();
        String string = this.s0.getText().toString();
        if (TextUtils.isEmpty(string)) {
            sn3.T(this.s0);
            m3(V0(dc2.j7, this.s0.getHint()));
            return;
        }
        String strTrim = this.t0.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            sn3.T(this.t0);
            m3(V0(dc2.j7, this.t0.getHint()));
        } else {
            String strX = sj3.a.x(strTrim, sg1.j().U0());
            this.v0.o(string);
            this.v0.q(strX);
            ((c03) nz2.l(this.v0).m(new n71() { // from class: ps0
                @Override // defpackage.n71
                public final Object apply(Object obj) {
                    return at0.a3(this.c, (xc1) obj);
                }
            }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: qs0
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    at0.Y2(this.c, (Integer) obj);
                }
            }, new c73());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        od3.f(view);
        view.findViewById(ub2.X1).setOnClickListener(new a());
        ImageView imageView = (ImageView) view.findViewById(ub2.h0);
        imageView.setImageDrawable(i33.a(F(), mb2.u));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: rs0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.g3();
            }
        });
        ImageView imageView2 = (ImageView) view.findViewById(ub2.j0);
        this.w0 = imageView2;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: ss0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.f3();
            }
        });
        this.s0 = (EditText) view.findViewById(ub2.B);
        this.t0 = (EditText) view.findViewById(ub2.C);
        ImageView imageView3 = (ImageView) view.findViewById(ub2.o0);
        this.u0 = imageView3;
        imageView3.setOnLongClickListener(new View.OnLongClickListener() { // from class: ts0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return at0.Z2(this.a, view2);
            }
        });
        this.u0.setOnClickListener(new View.OnClickListener() { // from class: us0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                at0.W2(this.a, view2);
            }
        });
        if (this.q0.f()) {
            this.u0.setVisibility(8);
            this.w0.setVisibility(8);
        }
        this.o0.g.g(Y0(), new fx1() { // from class: vs0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.l3((xc1) obj);
            }
        });
    }

    public final void g3() {
        this.o0.l(null);
    }

    public final void l3(xc1 xc1Var) {
        this.v0 = xc1Var;
        if (xc1Var == null) {
            return;
        }
        this.t0.setText(xc1Var.g());
        this.s0.setText(xc1Var.e());
        if (this.q0.f()) {
            return;
        }
        i3(xc1Var.g());
    }

    public final void m3(String str) {
        new q61.b(F()).l(((yz0) x2()).c3()).h(mb2.r2).k(str).a().q();
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.p0 = sg1.f();
        this.q0 = sg1.j().Q2();
        this.r0 = if3.m(F());
        if (H0() != null) {
            this.o0 = (zz0) new k(H0()).a(zz0.class);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View x1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ScrollView scrollView = new ScrollView(F());
        layoutInflater.inflate(yb2.k, (ViewGroup) scrollView, true);
        return scrollView;
    }
}
