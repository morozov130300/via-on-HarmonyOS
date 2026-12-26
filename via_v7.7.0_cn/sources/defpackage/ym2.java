package defpackage;

import android.R;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tuyafeng.support.dialog.a;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ym2 extends zy2 {
    public tl2 r0;
    public r73 s0;
    public ScrollView t0;
    public EditText u0;
    public int v0 = -1;
    public pe3 w0;
    public u33 x0;
    public String y0;

    public static /* synthetic */ void Y2(ym2 ym2Var, Runnable runnable, Integer num) {
        ym2Var.getClass();
        if (num.intValue() == 0) {
            return;
        }
        ym2Var.v0 = num.intValue();
        ym2Var.I0().y1("script_result_v2", kv.b().d("id", ym2Var.v0).a());
        if (runnable != null) {
            runnable.run();
        }
    }

    public static /* synthetic */ void a3(final ym2 ym2Var, View view) {
        ym2Var.getClass();
        ym2Var.r3(new Runnable() { // from class: om2
            @Override // java.lang.Runnable
            public final void run() {
                uu.P(this.c.F(), "https://www.tampermonkey.net/documentation.php");
            }
        });
    }

    public static /* synthetic */ Integer c3(ym2 ym2Var, tq2 tq2Var, il2 il2Var) {
        int iB;
        if (tq2Var != null) {
            ym2Var.getClass();
            il2Var.f(tq2Var.j());
            iB = ym2Var.r0.k(tq2Var.e(), il2Var) ? tq2Var.e() : 0;
        } else {
            iB = ym2Var.r0.b(il2Var);
        }
        return Integer.valueOf(iB);
    }

    public static /* synthetic */ void d3(ym2 ym2Var, Reference reference) {
        ym2Var.getClass();
        TextView textView = (TextView) reference.get();
        if (textView == null) {
            return;
        }
        ym2Var.x0.f(100);
        textView.setAlpha(1.0f);
        textView.setEnabled(true);
    }

    public static /* synthetic */ void e3(ym2 ym2Var, ProgressBar progressBar) {
        ce3.k(ym2Var.u0);
        ce3.i(ym2Var.t0);
        progressBar.setProgressDrawable(xd3.C(ym2Var.F()));
    }

    public static /* synthetic */ void f3(final ym2 ym2Var, String str) {
        ym2Var.getClass();
        ym2Var.y0 = yv0.c(str);
        final WeakReference weakReference = new WeakReference(ym2Var.u0);
        od3.g(ym2Var.u0, str, new Runnable() { // from class: vm2
            @Override // java.lang.Runnable
            public final void run() {
                ym2.d3(this.c, weakReference);
            }
        });
    }

    public static /* synthetic */ void l3(ym2 ym2Var, View view, a.d dVar) {
        ym2Var.u0.getText().replace(0, 0, "// ==UserScript==\n// @name         New Userscript\n// @namespace    https://viayoo.com/\n// @version      0.1\n// @description  try to take over the world!\n// @author       You\n// @run-at       document-end\n// @match        https://*/*\n// @grant        none\n// ==/UserScript==\n\n");
        ym2Var.u0.clearFocus();
        ym2Var.t0.scrollTo(0, 0);
        sn3.h(ym2Var.t0, true);
    }

    public static Bundle m3(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("id", i);
        return bundle;
    }

    public static Bundle n3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o3() {
        super.R2();
    }

    private boolean p3() {
        if (!this.u0.isEnabled()) {
            return true;
        }
        String string = this.u0.getText().toString();
        return string.isEmpty() || yv0.c(string).equals(this.y0);
    }

    private void q3() {
        he3.a("load script code for %d", Integer.valueOf(this.v0));
        this.u0.setEnabled(false);
        this.u0.setAlpha(0.25f);
        this.x0.f(30);
        ((as1) pr1.i(new Callable() { // from class: sm2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ym2 ym2Var = this.c;
                return ym2Var.r0.e(ym2Var.v0);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.a(Y0()))).a(new l20() { // from class: tm2
            @Override // defpackage.l20
            public final void accept(Object obj) {
                ym2.f3(this.c, (String) obj);
            }
        }, new c73());
    }

    private void r3(final Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (p3()) {
            runnable.run();
        } else {
            a.m(F()).k0(dc2.P8).O(dc2.f2).d0(dc2.Sb, new a.c() { // from class: wm2
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    this.a.s3(runnable);
                }
            }).V(dc2.E4, new View.OnClickListener() { // from class: xm2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    runnable.run();
                }
            }).m0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s3(final Runnable runnable) {
        if (!this.u0.isEnabled()) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        String string = this.u0.getText().toString();
        final tq2 tq2VarJ = this.r0.j(this.v0);
        final il2 il2VarE = il2.e(string, tq2VarJ == null ? null : tq2VarJ.b());
        if (il2VarE == null) {
            a.m(F()).k0(dc2.l).O(dc2.P1).d0(dc2.U8, new a.c() { // from class: lm2
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, a.d dVar) {
                    ym2.l3(this.a, view, dVar);
                }
            }).V(dc2.U0, null).m0();
        } else {
            ((c03) nz2.k(new Callable() { // from class: mm2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return ym2.c3(this.c, tq2VarJ, il2VarE);
                }
            }).r(tk2.c()).n(j4.b()).t(ji2.a(Y0()))).a(new l20() { // from class: nm2
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    ym2.Y2(this.c, runnable, (Integer) obj);
                }
            }, new qx2());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t3() {
        if (!this.u0.isEnabled() && p3()) {
            o3();
        }
        s3(new rm2(this));
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        EditText editText = this.u0;
        if (editText != null) {
            m6.c(editText);
        }
        super.J1();
    }

    @Override // defpackage.zy2
    public void R2() {
        r3(new rm2(this));
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        this.s0 = (r73) view.findViewById(sn3.a);
        u3(true);
        int i = t0() != null ? t0().getInt("id", -1) : -1;
        this.v0 = i;
        pe3 pe3Var = this.w0;
        if (i > 0) {
            pe3Var.setTitle(U0(dc2.c4));
            q3();
            return;
        }
        pe3Var.setTitle(U0(dc2.n));
        String string = t0() == null ? null : t0().getString("url");
        String strReplace = (sj3.a.u(string) ? "// ==UserScript==\n// @name         New Userscript\n// @namespace    https://viayoo.com/\n// @version      0.1\n// @description  try to take over the world!\n// @author       You\n// @run-at       document-end\n// @match        https://*/*\n// @grant        none\n// ==/UserScript==\n\n(function() {\n    'use strict';\n\n    // Your code here...\n})();".replace("https://*/*", string) : "// ==UserScript==\n// @name         New Userscript\n// @namespace    https://viayoo.com/\n// @version      0.1\n// @description  try to take over the world!\n// @author       You\n// @run-at       document-end\n// @match        https://*/*\n// @grant        none\n// ==/UserScript==\n\n(function() {\n    'use strict';\n\n    // Your code here...\n})();").replace("https://viayoo.com/", "https://viayoo.com/" + f53.b(6));
        this.u0.setText(strReplace);
        this.y0 = yv0.c(strReplace);
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(F());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        yy0 yy0Var = new yy0(F());
        this.t0 = yy0Var;
        yy0Var.setFillViewport(true);
        ce3.g(this.t0);
        this.u0 = new EditText(F());
        int iF = sn3.f(F(), 12.0f);
        this.u0.setPadding(iF, sn3.f(F(), 16.0f), iF, sn3.f(F(), 48.0f));
        this.u0.setBackgroundColor(0);
        od3.h(this.u0);
        this.u0.setInputType(655361);
        this.u0.setTextSize(0, xd3.w(F()));
        this.u0.setGravity(51);
        this.u0.setTypeface(Typeface.MONOSPACE);
        this.u0.setHint(U0(dc2.dc));
        ce3.p(this.u0, false);
        final ProgressBar progressBar = new ProgressBar(F(), null, R.attr.progressBarStyleHorizontal);
        progressBar.setIndeterminate(false);
        progressBar.setMax(100);
        progressBar.setProgress(1);
        this.x0 = new u33(progressBar);
        this.t0.addView(this.u0, -1, -2);
        frameLayout.addView(this.t0, -1, -1);
        frameLayout.addView(progressBar, new FrameLayout.LayoutParams(-1, sn3.f(F(), 3.0f)));
        U2(new Runnable() { // from class: qm2
            @Override // java.lang.Runnable
            public final void run() {
                ym2.e3(this.c, progressBar);
            }
        });
        return frameLayout;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.c4);
        pe3Var.d(dc2.g6, mb2.A0, new View.OnClickListener() { // from class: km2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ym2 ym2Var = this.a;
                a.m(ym2Var.F()).k0(dc2.g6).P(Html.fromHtml(ym2Var.U0(dc2.gd))).d0(dc2.U8, null).Z(dc2.A7, new View.OnClickListener() { // from class: um2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ym2.a3(ym2Var, view2);
                    }
                }).m0();
            }
        });
        pe3Var.e(dc2.Rb, new View.OnClickListener() { // from class: pm2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.t3();
            }
        });
        this.w0 = pe3Var;
    }

    @Override // defpackage.zy2
    public boolean l() {
        return p3();
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        this.r0 = kb3.c().b();
    }

    public final void u3(boolean z) {
        this.s0.setGestureEnabled(!z);
        this.u0.setFocusable(z);
        if (z) {
            return;
        }
        m6.c(this.u0);
    }
}
