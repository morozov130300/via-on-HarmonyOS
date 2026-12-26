package mark.via.browser;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.tuyafeng.support.utils.FragmentUtils;
import defpackage.ab2;
import defpackage.as1;
import defpackage.az2;
import defpackage.c03;
import defpackage.cr;
import defpackage.dc2;
import defpackage.e00;
import defpackage.f12;
import defpackage.f5;
import defpackage.f53;
import defpackage.fb2;
import defpackage.j4;
import defpackage.ji2;
import defpackage.l20;
import defpackage.l42;
import defpackage.l73;
import defpackage.lk0;
import defpackage.mb2;
import defpackage.nm3;
import defpackage.nz2;
import defpackage.pe0;
import defpackage.pf0;
import defpackage.pr1;
import defpackage.qc;
import defpackage.qf0;
import defpackage.ql1;
import defpackage.qx2;
import defpackage.s32;
import defpackage.sg1;
import defpackage.sj3;
import defpackage.sn3;
import defpackage.t22;
import defpackage.tk2;
import defpackage.ub2;
import defpackage.v42;
import defpackage.v51;
import defpackage.y42;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.Callable;
import mark.via.browser.PassController;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class PassController implements qf0 {
    public final Fragment c;
    public final l73 e;
    public final qc m;
    public cr n;
    public long o;
    public String p;
    public String q;
    public long r;
    public long s;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements cr.e {
        public a() {
        }

        @Override // cr.e
        public void a() {
            PassController.this.O();
        }

        @Override // cr.e
        public void b(t22 t22Var) {
            PassController.this.F(t22Var);
        }

        @Override // cr.e
        public void c() {
            FragmentUtils.i(PassController.this.c, v42.class);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends az2 {
        public final /* synthetic */ long b;
        public final /* synthetic */ t22 c;
        public final /* synthetic */ WeakReference d;
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ long g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, long j, t22 t22Var, WeakReference weakReference, String str, String str2, long j2) {
            super(context);
            this.b = j;
            this.c = t22Var;
            this.d = weakReference;
            this.e = str;
            this.f = str2;
            this.g = j2;
        }

        public static /* synthetic */ void b(final b bVar, WeakReference weakReference, final long j, final String str, String str2, final long j2, final t22 t22Var) {
            bVar.getClass();
            final WebView webView = (WebView) weakReference.get();
            if (webView != null && webView == PassController.this.e.get() && j == PassController.this.s && TextUtils.equals(str, webView.getUrl())) {
                String strM = f53.m(t22Var.h());
                String strM2 = f53.m(t22Var.e());
                if (str2 != null) {
                    lk0.q(webView, str2, "fillPassword", "origin", PassController.this.q, "form", Long.valueOf(j2), "user", strM, "pass", strM2);
                } else {
                    webView.evaluateJavascript(y42.a.a(strM, strM2, j2), new ValueCallback() { // from class: x22
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            PassController.b.d(this.a, j, webView, str, j2, t22Var, (String) obj);
                        }
                    });
                }
            }
        }

        public static /* synthetic */ t22 c(t22 t22Var) {
            t22 t22VarF = sg1.i().f(t22Var.b());
            if (t22VarF == null) {
                return null;
            }
            if (t22VarF.h() == null && t22VarF.e() == null) {
                return null;
            }
            return t22VarF;
        }

        public static /* synthetic */ void d(b bVar, long j, WebView webView, String str, long j2, t22 t22Var, String str2) {
            if (j == PassController.this.s && webView == PassController.this.e.get() && TextUtils.equals(str, webView.getUrl())) {
                if (j2 > 0 && !"1".equals(str2)) {
                    PassController.this.E();
                } else {
                    if (!"0".equals(str2) || PassController.this.n == null) {
                        return;
                    }
                    PassController.this.n.setPassDetail(t22Var);
                }
            }
        }

        @Override // defpackage.rc
        public void onSuccess() {
            if (PassController.this.c.X0() == null || this.b != PassController.this.s) {
                return;
            }
            final t22 t22Var = this.c;
            as1 as1Var = (as1) pr1.i(new Callable() { // from class: v22
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return PassController.b.c(t22Var);
                }
            }).o(tk2.c()).l(j4.b()).q(ji2.a(PassController.this.c.Y0()));
            final WeakReference weakReference = this.d;
            final long j = this.b;
            final String str = this.e;
            final String str2 = this.f;
            final long j2 = this.g;
            as1Var.a(new l20() { // from class: w22
                @Override // defpackage.l20
                public final void accept(Object obj) {
                    PassController.b.b(this.c, weakReference, j, str, str2, j2, (t22) obj);
                }
            }, new qx2());
        }
    }

    public PassController(Fragment fragment, l73 l73Var) {
        this.c = fragment;
        this.e = l73Var;
        this.m = new pe0(fragment);
        FragmentUtils.f(fragment, this);
    }

    public static /* synthetic */ void e(PassController passController, Boolean bool) {
        passController.getClass();
        if (bool.booleanValue()) {
            ab2.p(passController.c.f0(), dc2.la, mb2.n1);
        }
    }

    public static /* synthetic */ void g(final PassController passController, final String str, String str2, final String str3, f12 f12Var) {
        passController.getClass();
        if (!f12Var.d()) {
            passController.C(str, str2, str3);
        } else {
            if (str3.equals(((t22) f12Var.b()).e())) {
                return;
            }
            final t22 t22Var = (t22) f12Var.b();
            com.tuyafeng.support.dialog.a.m(passController.c.F()).k0(dc2.vf).P(passController.c.V0(dc2.j2, sj3.a.f(str))).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: mark.via.browser.p0
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, com.tuyafeng.support.dialog.a.d dVar) {
                    PassController.l(this.a, t22Var, str3, str, view, dVar);
                }
            }).V(dc2.U0, null).m0();
        }
    }

    public static /* synthetic */ f12 h(String str, String str2) {
        l42 l42VarI = sg1.i();
        if (!l42VarI.p(str)) {
            return null;
        }
        String strM = l42VarI.m(sj3.a.f(str), str2);
        return f12.f(strM != null ? l42VarI.f(strM) : null);
    }

    public static /* synthetic */ void l(final PassController passController, final t22 t22Var, String str, String str2, View view, com.tuyafeng.support.dialog.a.d dVar) {
        passController.getClass();
        t22Var.m(str);
        t22Var.o(str2);
        t22Var.n(System.currentTimeMillis());
        ((c03) nz2.k(new Callable() { // from class: mark.via.browser.r0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                t22 t22Var2 = t22Var;
                return Boolean.valueOf(sg1.i().b(t22Var2.b(), t22Var2));
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(passController.c.Y0()))).a(new l20() { // from class: mark.via.browser.s0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                PassController.e(this.c, (Boolean) obj);
            }
        }, new qx2());
    }

    public static /* synthetic */ void m(PassController passController, long j, cr crVar, long j2, String str, f12 f12Var) {
        if (j == passController.o && passController.n == crVar && j2 == passController.s && TextUtils.equals(str, passController.H())) {
            if (f12Var.d()) {
                crVar.setPassList((List) f12Var.c());
            }
            passController.M(crVar, f12Var.d());
        }
    }

    public static /* synthetic */ void n(PassController passController, long j, String str, Bundle bundle) {
        t22 t22VarH;
        passController.getClass();
        String string = bundle.getString("id");
        if (string != null && j == passController.s && (t22VarH = sg1.i().h(string)) != null) {
            passController.F(t22VarH);
        }
        passController.c.u0().x("passresult");
    }

    public static /* synthetic */ void q(final PassController passController, final String str, String str2, String str3, View view, int i, long j) {
        passController.getClass();
        if (i == 1) {
            tk2.c().d(new Runnable() { // from class: mark.via.browser.h0
                @Override // java.lang.Runnable
                public final void run() {
                    sg1.i().c(str, false);
                }
            });
            return;
        }
        if (i == 2) {
            return;
        }
        final t22 t22Var = new t22();
        t22Var.j(UUID.randomUUID().toString().toLowerCase(Locale.ROOT));
        t22Var.k(sj3.a.f(str));
        t22Var.o(str);
        t22Var.p(str2);
        t22Var.m(str3);
        t22Var.i(System.currentTimeMillis());
        t22Var.n(t22Var.a());
        ((c03) nz2.k(new Callable() { // from class: mark.via.browser.i0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(sg1.i().o(t22Var));
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(passController.c.Y0()))).a(new l20() { // from class: mark.via.browser.j0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                PassController.t(this.c, (Boolean) obj);
            }
        }, new qx2());
    }

    public static /* synthetic */ f12 r(String str) {
        l42 l42VarI = sg1.i();
        return f12.f(!l42VarI.j() ? l42VarI.e(str) : null);
    }

    public static /* synthetic */ void t(PassController passController, Boolean bool) {
        passController.getClass();
        if (bool.booleanValue()) {
            ab2.p(passController.c.f0(), dc2.ja, mb2.n1);
        }
    }

    public static /* synthetic */ void u(PassController passController, long j, t22 t22Var, View view, com.tuyafeng.support.dialog.a.d dVar) {
        if (j == passController.s) {
            passController.G(t22Var);
        }
    }

    public final void C(final String str, final String str2, final String str3) {
        com.tuyafeng.support.dialog.a.m(this.c.f0()).l0(this.c.V0(dc2.g2, sj3.a.f(str))).x(true).H(sn3.f(this.c.F(), 268.0f)).E(new String[]{this.c.U0(dc2.Vb), this.c.U0(dc2.v8), this.c.U0(dc2.U0)}, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: mark.via.browser.g0
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i, long j) {
                PassController.q(this.a, str, str2, str3, view, i, j);
            }
        }).m0();
    }

    public void D(final String str, final String str2, final String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        ((as1) pr1.i(new Callable() { // from class: mark.via.browser.l0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return PassController.h(str, str2);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.a(this.c.Y0()))).a(new l20() { // from class: mark.via.browser.m0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                PassController.g(this.c, str, str2, str3, (f12) obj);
            }
        }, new qx2());
    }

    public void E() {
        this.s++;
        this.p = null;
        this.q = null;
        this.r = 0L;
        this.o++;
        cr crVar = this.n;
        if (crVar != null) {
            nm3.c(crVar).i(null).b();
            this.n.setVisibility(8);
            this.n.setPassList(Collections.EMPTY_LIST);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        if (r0.startsWith(r8.q + "/") != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F(final defpackage.t22 r9) {
        /*
            r8 = this;
            java.lang.String r0 = r8.H()
            java.lang.String r1 = r8.q
            if (r1 == 0) goto L5a
            if (r0 == 0) goto L24
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r8.q
            r1.append(r2)
            java.lang.String r2 = "/"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L24
            goto L5a
        L24:
            long r0 = r8.s
            androidx.fragment.app.Fragment r2 = r8.c
            android.content.Context r2 = r2.F()
            com.tuyafeng.support.dialog.a r2 = com.tuyafeng.support.dialog.a.m(r2)
            androidx.fragment.app.Fragment r3 = r8.c
            int r4 = defpackage.dc2.v5
            java.lang.String r5 = r8.q
            r6 = 1
            java.lang.Object[] r6 = new java.lang.Object[r6]
            r7 = 0
            r6[r7] = r5
            java.lang.String r3 = r3.V0(r4, r6)
            com.tuyafeng.support.dialog.a r2 = r2.l0(r3)
            int r3 = defpackage.dc2.U8
            mark.via.browser.k0 r4 = new mark.via.browser.k0
            r4.<init>()
            com.tuyafeng.support.dialog.a r9 = r2.d0(r3, r4)
            int r0 = defpackage.dc2.U0
            r1 = 0
            com.tuyafeng.support.dialog.a r9 = r9.V(r0, r1)
            r9.m0()
            return
        L5a:
            r8.G(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mark.via.browser.PassController.F(t22):void");
    }

    public final void G(t22 t22Var) {
        f5 f5Var = (f5) this.e.get();
        if (f5Var == null) {
            return;
        }
        WeakReference weakReference = new WeakReference(f5Var);
        String str = this.p;
        long j = this.r;
        long j2 = this.s;
        String url = f5Var.getUrl();
        if (lk0.u() && str == null) {
            return;
        }
        this.m.a(this.c.U0(dc2.u5), this.c.U0(dc2.pf), new b(this.c.F(), j2, t22Var, weakReference, url, str, j));
    }

    public final String H() {
        f5 f5Var = (f5) this.e.get();
        if (f5Var == null) {
            return null;
        }
        return f5Var.getUrl();
    }

    public void I(ViewGroup viewGroup, View view) {
        if (this.n != null) {
            return;
        }
        this.n = new cr(this.c.F());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, sn3.f(this.c.F(), 40.0f));
        layoutParams.addRule(8, ub2.W);
        layoutParams.alignWithParent = true;
        this.n.setLayoutParams(layoutParams);
        this.n.setBackgroundColor(e00.a(this.c.F(), fb2.d));
        this.n.setVisibility(8);
        this.n.setCallback(new a());
        viewGroup.addView(this.n, Math.max(viewGroup.indexOfChild(view), 0) + 1);
    }

    public void J(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("page", null);
        String strOptString2 = jSONObject.optString("origin", null);
        if (!lk0.u() || (!TextUtils.isEmpty(strOptString) && sj3.a.u(strOptString2))) {
            long jOptLong = jSONObject.optLong("form");
            String strOptString3 = jSONObject.optString("action");
            if (!"requestPassword".equals(strOptString3)) {
                if ("updatePassword".equals(strOptString3)) {
                    String strOptString4 = jSONObject.optString("url");
                    if (strOptString2 == null) {
                        if (!TextUtils.equals(strOptString4, H())) {
                            return;
                        }
                    } else if (!strOptString4.startsWith(strOptString2.concat("/"))) {
                        return;
                    }
                    D(strOptString4, jSONObject.optString("user"), jSONObject.optString("pass"));
                    return;
                }
                return;
            }
            if (jSONObject.optInt("show") <= 0 || jOptLong <= 0) {
                if (TextUtils.equals(this.p, strOptString) && this.r == jOptLong) {
                    if (jSONObject.optBoolean("retired")) {
                        E();
                        return;
                    } else {
                        P(false);
                        return;
                    }
                }
                return;
            }
            if (!TextUtils.equals(this.p, strOptString) || this.r != jOptLong) {
                E();
                this.p = strOptString;
                this.q = strOptString2;
                this.r = jOptLong;
            }
            P(true);
        }
    }

    public void K(ViewGroup viewGroup, View view) {
        if (this.n == null) {
            return;
        }
        L();
        I(viewGroup, view);
    }

    public final void L() {
        cr crVar = this.n;
        if (crVar != null) {
            nm3.c(crVar).i(null).b();
            ViewParent parent = this.n.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.n);
            }
            this.n = null;
        }
    }

    public final void M(final cr crVar, boolean z) {
        nm3.c(crVar).i(null).b();
        if (crVar.getVisibility() != 0) {
            if (!z) {
                return;
            }
            crVar.setAlpha(0.0f);
            crVar.setVisibility(0);
        }
        nm3.c(crVar).a(z ? 1.0f : 0.0f).i(z ? null : new Runnable() { // from class: mark.via.browser.q0
            @Override // java.lang.Runnable
            public final void run() {
                crVar.setVisibility(8);
            }
        }).d(150L).f();
    }

    public void N(float f) {
        cr crVar = this.n;
        if (crVar != null) {
            if (f == 0.0f || crVar.getVisibility() == 0) {
                this.n.setTranslationY(f);
            }
        }
    }

    public final void O() {
        final long j = this.s;
        this.c.u0().z1("passresult", this.c, new v51() { // from class: mark.via.browser.f0
            @Override // defpackage.v51
            public final void a(String str, Bundle bundle) {
                PassController.n(this.a, j, str, bundle);
            }
        });
        sj3 sj3Var = sj3.a;
        String strH = this.q;
        if (strH == null) {
            strH = H();
        }
        s32.v3(sj3Var.f(strH)).f3(this.c.u0(), s32.class.getSimpleName());
    }

    public void P(boolean z) {
        final long j = this.o + 1;
        this.o = j;
        final cr crVar = this.n;
        if (crVar == null) {
            return;
        }
        if (!z) {
            M(crVar, false);
            return;
        }
        final String strH = H();
        final String str = this.q;
        if (str == null) {
            str = strH;
        }
        final long j2 = this.s;
        ((c03) nz2.k(new Callable() { // from class: mark.via.browser.n0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return PassController.r(str);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(this.c.Y0()))).a(new l20() { // from class: mark.via.browser.o0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                PassController.m(this.c, j, crVar, j2, strH, (f12) obj);
            }
        }, new qx2());
    }

    @Override // defpackage.qf0
    public /* synthetic */ void c(ql1 ql1Var) {
        pf0.f(this, ql1Var);
    }

    @Override // defpackage.qf0
    public /* synthetic */ void d(ql1 ql1Var) {
        pf0.e(this, ql1Var);
    }

    @Override // defpackage.qf0
    public /* synthetic */ void f(ql1 ql1Var) {
        pf0.c(this, ql1Var);
    }

    @Override // defpackage.qf0
    public void i(ql1 ql1Var) {
        E();
        this.c.u0().x("passresult");
        L();
    }

    @Override // defpackage.qf0
    public /* synthetic */ void j(ql1 ql1Var) {
        pf0.d(this, ql1Var);
    }

    @Override // defpackage.qf0
    public /* synthetic */ void k(ql1 ql1Var) {
        pf0.a(this, ql1Var);
    }
}
