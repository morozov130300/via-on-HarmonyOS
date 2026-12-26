package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import com.tuyafeng.blocker.utils.FilterUtils;
import com.tuyafeng.support.dialog.a;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ja0 extends zy2 {
    public EditText r0;
    public String s0;
    public ae t0;
    public String u0 = "";

    public static /* synthetic */ m22 Y2(ja0 ja0Var, String str) {
        if (!ja0Var.t0.r(str)) {
            return new m22(Boolean.FALSE, null);
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.split("\n")) {
            if (!str2.isEmpty() && str2.charAt(0) != '!' && FilterUtils.w(str2) == null) {
                arrayList.add(str2);
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(0, ja0Var.F().getString(dc2.I5));
        }
        return new m22(Boolean.TRUE, arrayList);
    }

    public static /* synthetic */ void a3(ja0 ja0Var, ScrollView scrollView) {
        ce3.k(ja0Var.r0);
        ce3.i(scrollView);
    }

    public static /* synthetic */ void c3(ja0 ja0Var, final Runnable runnable, m22 m22Var) {
        ja0Var.getClass();
        Object obj = m22Var.b;
        if (obj != null && !((List) obj).isEmpty()) {
            a.m(ja0Var.F()).k0(dc2.hg).P(TextUtils.join("\n", (Iterable) m22Var.b)).v(false).w(false).d0(dc2.U8, new a.c() { // from class: z90
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    ja0.e3(runnable, view, dVar);
                }
            }).m0();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public static /* synthetic */ void e3(Runnable runnable, View view, a.d dVar) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public static /* synthetic */ void h3(final ja0 ja0Var, View view) {
        ja0Var.getClass();
        ja0Var.p3(new Runnable() { // from class: y90
            @Override // java.lang.Runnable
            public final void run() {
                uu.P(this.c.F(), "https://help.eyeo.com/en/adblockplus/how-to-write-filters");
            }
        });
    }

    public static /* synthetic */ f12 i3(ja0 ja0Var) {
        ja0Var.getClass();
        return f12.f(t11.M(new File(ja0Var.s0)));
    }

    public static /* synthetic */ void j3(ja0 ja0Var, f12 f12Var) {
        ja0Var.getClass();
        if (!f12Var.d()) {
            ja0Var.u0 = "";
            return;
        }
        String str = (String) f12Var.b();
        ja0Var.u0 = yv0.c(str);
        ja0Var.r0.setText(str);
    }

    private void o3() {
        ((c03) nz2.k(new Callable() { // from class: w90
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ja0.i3(this.c);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: aa0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ja0.j3(this.c, (f12) obj);
            }
        }, new qx2());
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        EditText editText = this.r0;
        if (editText != null) {
            m6.c(editText);
        }
        super.J1();
    }

    @Override // defpackage.zy2
    public void R2() {
        p3(new ca0(this));
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.s0 = this.t0.e();
        o3();
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        final yy0 yy0Var = new yy0(F());
        yy0Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        yy0Var.setFillViewport(true);
        ce3.g(yy0Var);
        EditText editText = new EditText(F());
        this.r0 = editText;
        sn3.P(editText, sn3.f(F(), 12.0f), sn3.f(F(), 16.0f));
        this.r0.setBackgroundColor(0);
        od3.h(this.r0);
        this.r0.setInputType(655361);
        this.r0.setTextSize(0, xd3.w(F()));
        this.r0.setGravity(48);
        this.r0.setTypeface(Typeface.MONOSPACE);
        this.r0.setHint(dc2.W8);
        ce3.p(this.r0, false);
        yy0Var.addView(this.r0, -1, -2);
        U2(new Runnable() { // from class: ba0
            @Override // java.lang.Runnable
            public final void run() {
                ja0.a3(this.c, yy0Var);
            }
        });
        return yy0Var;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.N2);
        pe3Var.d(dc2.g6, mb2.A0, new View.OnClickListener() { // from class: da0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.n3();
            }
        });
        pe3Var.e(dc2.Rb, new View.OnClickListener() { // from class: ea0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.r3();
            }
        });
    }

    @Override // defpackage.zy2
    public boolean l() {
        return m3();
    }

    public final void l3() {
        super.R2();
    }

    public final boolean m3() {
        return yv0.c(this.r0.getText().toString()).equals(this.u0);
    }

    public final void n3() {
        a.m(F()).k0(dc2.g6).O(dc2.fd).d0(dc2.U8, null).Z(dc2.A7, new View.OnClickListener() { // from class: ha0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ja0.h3(this.a, view);
            }
        }).m0();
    }

    public final void p3(final Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (m3()) {
            runnable.run();
        } else {
            a.m(F()).k0(dc2.P8).O(dc2.f2).d0(dc2.Sb, new a.c() { // from class: fa0
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    this.a.q3(runnable);
                }
            }).V(dc2.E4, new View.OnClickListener() { // from class: ga0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    runnable.run();
                }
            }).m0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void q1(Context context) {
        super.q1(context);
        sg1.b(context).r(this);
    }

    public final void q3(final Runnable runnable) {
        final String string = this.r0.getText().toString();
        ((c03) nz2.k(new Callable() { // from class: ia0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ja0.Y2(this.c, string);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: x90
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ja0.c3(this.c, runnable, (m22) obj);
            }
        }, new qx2());
    }

    public final void r3() {
        if (m3()) {
            l3();
        } else {
            q3(new ca0(this));
        }
    }
}
