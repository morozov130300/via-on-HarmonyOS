package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tuyafeng.support.dialog.a;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class h32 extends zy2 {
    public final qc A0 = new pe0(this);
    public boolean B0 = false;
    public l42 r0;
    public EditText s0;
    public EditText t0;
    public EditText u0;
    public EditText v0;
    public pe3 w0;
    public String x0;
    public LinearLayout y0;
    public t22 z0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends az2 {
        public a(Context context) {
            super(context);
        }

        @Override // defpackage.az2, defpackage.rc
        public void onCancel() {
            h32.this.j3();
        }

        @Override // defpackage.rc
        public void onSuccess() {
            h32.this.y0.setVisibility(0);
        }
    }

    public static /* synthetic */ t22 Z2(h32 h32Var, String str) {
        t22 t22VarF = h32Var.r0.f(str);
        return t22VarF == null ? new t22() : t22VarF;
    }

    public static /* synthetic */ void b3(h32 h32Var) {
        ce3.k(h32Var.s0);
        ce3.k(h32Var.t0);
        ce3.k(h32Var.u0);
        ce3.k(h32Var.v0);
        sn3.N(h32Var.u0);
    }

    public static /* synthetic */ void c3(h32 h32Var, t22 t22Var) {
        h32Var.z0 = t22Var;
        if (t22Var.b() != null) {
            h32Var.w0.setTitle(h32Var.U0(dc2.c4));
        }
        h32Var.s0.setText(t22Var.c());
        h32Var.t0.setText(t22Var.h());
        h32Var.u0.setText(t22Var.e());
        h32Var.v0.setText(t22Var.d());
        h32Var.x0 = yv0.c(t22Var.c(), t22Var.h(), t22Var.e(), f53.m(t22Var.d()));
    }

    public static /* synthetic */ void d3(h32 h32Var, Boolean bool) {
        h32Var.getClass();
        if (bool.booleanValue()) {
            Bundle bundle = new Bundle();
            bundle.putString("result", h32Var.z0.b());
            h32Var.I0().y1("result", bundle);
            h32Var.j3();
        }
    }

    public static /* synthetic */ void e3(h32 h32Var, String str, View view, com.tuyafeng.support.dialog.a.d dVar) {
        h32Var.l3(str);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(h32Var.u0, "alpha", 1.0f, 0.0f, 1.0f, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(1200L);
        objectAnimatorOfFloat.start();
    }

    public static /* synthetic */ Boolean f3(h32 h32Var) {
        if (h32Var.z0.b() != null) {
            h32Var.z0.n(System.currentTimeMillis());
            return Boolean.valueOf(h32Var.r0.b(h32Var.z0.b(), h32Var.z0));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        h32Var.z0.j(UUID.randomUUID().toString().toLowerCase(Locale.ROOT));
        h32Var.z0.n(jCurrentTimeMillis);
        h32Var.z0.i(jCurrentTimeMillis);
        if (h32Var.r0.o(h32Var.z0)) {
            return Boolean.TRUE;
        }
        h32Var.z0.j(null);
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j3() {
        super.R2();
    }

    private boolean k3() {
        String strTrim = this.s0.getText().toString().trim();
        if (strTrim.contains("://")) {
            strTrim = sj3.a.f(strTrim);
        }
        String strC = yv0.c(cw0.a.d(strTrim), this.t0.getText().toString().trim(), this.u0.getText().toString().trim(), this.v0.getText().toString().trim());
        return (this.x0 == null && strC.isEmpty()) || strC.equals(this.x0);
    }

    private void l3(final String str) {
        ((c03) nz2.k(new Callable() { // from class: z22
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return h32.Z2(this.c, str);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: a32
            @Override // defpackage.l20
            public final void accept(Object obj) {
                h32.c3(this.c, (t22) obj);
            }
        }, new qx2());
    }

    public static Bundle m3(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n3(boolean z) {
        String strTrim = this.s0.getText().toString().trim();
        if (strTrim.contains("://")) {
            strTrim = sj3.a.f(strTrim);
        }
        String strD = cw0.a.d(strTrim);
        String strTrim2 = this.t0.getText().toString().trim();
        String strTrim3 = this.u0.getText().toString().trim();
        String strTrim4 = this.v0.getText().toString().trim();
        yv0.c(strD, strTrim2, strTrim3, strTrim4);
        if (k3()) {
            j3();
            return;
        }
        if (z) {
            com.tuyafeng.support.dialog.a.m(F()).k0(dc2.P8).O(dc2.f2).d0(dc2.Sb, new com.tuyafeng.support.dialog.a.c() { // from class: c32
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    this.a.n3(false);
                }
            }).V(dc2.E4, new View.OnClickListener() { // from class: d32
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.j3();
                }
            }).m0();
            return;
        }
        if (strD.isEmpty()) {
            ab2.j(this.s0, true);
            return;
        }
        if (strTrim2.isEmpty()) {
            ab2.j(this.t0, true);
            return;
        }
        if (strTrim3.isEmpty()) {
            ab2.j(this.u0, true);
            return;
        }
        final String strM = this.r0.m(strD, strTrim2);
        if (strM != null && !strM.equals(this.z0.b())) {
            com.tuyafeng.support.dialog.a.m(F()).k0(dc2.fa).P(V0(dc2.l2, strD)).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: e32
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    h32.e3(this.a, strM, view, dVar);
                }
            }).V(dc2.U0, null).m0();
            return;
        }
        this.z0.k(strD);
        this.z0.p(strTrim2);
        this.z0.m(strTrim3);
        this.z0.l(strTrim4);
        ((c03) nz2.k(new Callable() { // from class: f32
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return h32.f3(this.c);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: g32
            @Override // defpackage.l20
            public final void accept(Object obj) {
                h32.d3(this.c, (Boolean) obj);
            }
        }, new qx2());
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        m6.c(this.v0);
        super.J1();
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        f0().getWindow().setFlags(8192, 8192);
        if (this.B0) {
            this.y0.setVisibility(8);
            this.A0.a(U0(dc2.cg), U0(dc2.qf), new a(F()));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void R1() {
        f0().getWindow().clearFlags(8192);
        this.B0 = true;
        super.R1();
    }

    @Override // defpackage.zy2
    public void R2() {
        n3(true);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.r0 = sg1.i();
        od3.f(view);
        this.z0 = new t22();
        String string = t0() == null ? null : t0().getString("id");
        if (string == null || string.isEmpty()) {
            return;
        }
        l3(string);
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(F());
        this.y0 = linearLayout;
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.y0.setPaddingRelative(0, sn3.f(F(), 12.0f), 0, 0);
        this.y0.setOrientation(1);
        rr2 rr2Var = new rr2(F());
        o3(rr2Var);
        EditText editText = rr2Var.getEditText();
        this.s0 = editText;
        od3.h(editText);
        this.s0.setImeOptions(5);
        this.s0.setInputType(524289);
        this.s0.setHint(dc2.Cf);
        this.s0.setGravity(16);
        od3.m(this.s0, xd3.w(F()));
        rr2 rr2Var2 = new rr2(F());
        o3(rr2Var2);
        EditText editText2 = rr2Var2.getEditText();
        this.t0 = editText2;
        od3.h(editText2);
        this.t0.setImeOptions(5);
        this.t0.setInputType(524289);
        this.t0.setHint(dc2.Hf);
        this.t0.setGravity(16);
        od3.m(this.t0, xd3.w(F()));
        EditText editText3 = new EditText(F());
        this.u0 = editText3;
        o3(editText3);
        od3.h(this.u0);
        this.u0.setLines(1);
        this.u0.setMinLines(1);
        this.u0.setMaxLines(1);
        this.u0.setImeOptions(5);
        this.u0.setInputType(129);
        if (Build.VERSION.SDK_INT >= 26) {
            this.u0.setAutofillHints(new String[]{"password"});
        }
        this.u0.setHint(dc2.ea);
        this.u0.setGravity(16);
        od3.m(this.u0, xd3.w(F()));
        EditText editText4 = new EditText(F());
        this.v0 = editText4;
        o3(editText4);
        od3.h(this.v0);
        this.v0.setInputType(655361);
        this.v0.setLines(5);
        this.v0.setMaxLines(5);
        this.v0.setMinLines(5);
        this.v0.setTextSize(0, xd3.w(F()));
        this.v0.setHint(U0(dc2.O8));
        this.v0.setHorizontallyScrolling(false);
        this.v0.setGravity(48);
        ce3.p(this.v0, false);
        od3.d(this.v0);
        this.y0.addView(rr2Var);
        this.y0.addView(rr2Var2);
        this.y0.addView(this.u0);
        this.y0.addView(this.v0);
        U2(new Runnable() { // from class: y22
            @Override // java.lang.Runnable
            public final void run() {
                h32.b3(this.c);
            }
        });
        return this.y0;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        qe3.a(pe3Var, dc2.x8);
        pe3Var.e(dc2.Rb, new View.OnClickListener() { // from class: b32
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.n3(false);
            }
        });
        this.w0 = pe3Var;
    }

    @Override // defpackage.zy2
    public boolean l() {
        return k3();
    }

    public final void o3(View view) {
        int iF = sn3.f(F(), 16.0f);
        int iF2 = sn3.f(F(), 10.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(iF, 0, iF, sn3.f(F(), 12.0f));
        view.setLayoutParams(layoutParams);
        view.setPaddingRelative(view.getPaddingStart(), iF2, view.getPaddingEnd(), iF2);
        view.setBackgroundResource(mb2.g);
    }
}
