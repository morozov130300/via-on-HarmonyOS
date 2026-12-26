package mark.via.browser;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import com.tuyafeng.support.utils.FragmentUtils;
import defpackage.ab2;
import defpackage.c03;
import defpackage.dc2;
import defpackage.ed;
import defpackage.f5;
import defpackage.f53;
import defpackage.fl0;
import defpackage.fy0;
import defpackage.he3;
import defpackage.j4;
import defpackage.jd;
import defpackage.ji2;
import defpackage.l20;
import defpackage.l73;
import defpackage.lk0;
import defpackage.m22;
import defpackage.mb2;
import defpackage.nl0;
import defpackage.nz2;
import defpackage.o1;
import defpackage.o73;
import defpackage.pf0;
import defpackage.pn0;
import defpackage.q01;
import defpackage.q52;
import defpackage.qf0;
import defpackage.ql0;
import defpackage.ql1;
import defpackage.qn0;
import defpackage.qx2;
import defpackage.r82;
import defpackage.rh1;
import defpackage.rl0;
import defpackage.s20;
import defpackage.sj3;
import defpackage.sz1;
import defpackage.t11;
import defpackage.tk0;
import defpackage.tk2;
import defpackage.un0;
import defpackage.vp3;
import defpackage.w71;
import defpackage.x1;
import defpackage.xv;
import defpackage.y93;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import mark.via.browser.DownloadController;
import mark.via.common.util.LocalNetworkPermission;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class DownloadController implements nl0.a, qf0 {
    public final Fragment c;
    public final LocalNetworkPermission e;
    public final r82 m;
    public final l73 n;
    public final l73 o;
    public final w71 p;
    public final Runnable q;
    public final qn0 r;
    public final ed t;
    public fl0 u;
    public final x1 v;
    public final x1 w;
    public final x1 x;
    public final Map y = new WeakHashMap();
    public final sz1 z = new a();
    public final fy0 s = fy0.d();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements sz1 {
        public a() {
        }

        public static /* synthetic */ void a(a aVar, rl0 rl0Var, View view) {
            aVar.getClass();
            rh1.j(DownloadController.this.c.F(), rh1.b(rl0Var));
        }

        @Override // defpackage.sz1
        public void v(final rl0 rl0Var, int i, int i2) {
            if (DownloadController.this.c.l1()) {
                boolean zE = ql0.e(i2);
                if (ql0.a(i2)) {
                    String strQ = f53.q(rl0Var.l(), 24);
                    String strK = rl0Var.k();
                    boolean zEquals = "application/vnd.android.package-archive".equals(strK);
                    if (zE && zEquals) {
                        ab2.t(DownloadController.this.c.F(), DownloadController.this.c.V0(dc2.o5, strQ), mb2.R, dc2.Y6, new View.OnClickListener() { // from class: wk0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                DownloadController.a.a(this.a, rl0Var, view);
                            }
                        });
                        return;
                    }
                    if (zE && strK != null && strK.startsWith("image/")) {
                        un0.g(DownloadController.this.c.F(), rl0Var.f());
                    }
                    Context contextF = DownloadController.this.c.F();
                    DownloadController downloadController = DownloadController.this;
                    ab2.t(contextF, zE ? downloadController.c.V0(dc2.o5, strQ) : downloadController.c.V0(dc2.p5, strQ), zE ? mb2.R : mb2.r2, dc2.Xf, new View.OnClickListener() { // from class: xk0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            DownloadController.this.q.run();
                        }
                    });
                }
            }
        }
    }

    public DownloadController(final Fragment fragment, LocalNetworkPermission localNetworkPermission, final r82 r82Var, l73 l73Var, l73 l73Var2, w71 w71Var, Runnable runnable) {
        this.c = fragment;
        this.e = localNetworkPermission;
        this.m = r82Var;
        this.n = l73Var;
        this.o = l73Var2;
        this.p = w71Var;
        this.q = runnable;
        this.r = y93.q(fragment.F());
        this.t = ed.v(fragment.F());
        this.v = q52.d(fragment, dc2.xa, new Runnable() { // from class: mark.via.browser.f
            @Override // java.lang.Runnable
            public final void run() {
                this.c.C();
            }
        });
        this.w = fragment.t2(new o73(), new o1() { // from class: mark.via.browser.i
            @Override // defpackage.o1
            public final void a(Object obj) {
                DownloadController.n(this.a, fragment, r82Var, (Uri) obj);
            }
        });
        this.x = q52.e(fragment, null, null);
        FragmentUtils.f(fragment, this);
    }

    public static /* synthetic */ void e(DownloadController downloadController, fl0 fl0Var, Uri uri, View view, com.tuyafeng.support.dialog.a.d dVar) {
        downloadController.u = fl0Var;
        try {
            downloadController.w.a(uri);
        } catch (Exception e) {
            he3.j(e);
        }
    }

    public static /* synthetic */ void l(final DownloadController downloadController, final View view, final fl0 fl0Var, final WebView webView, final File file, final String str, final long j, final int i) {
        downloadController.getClass();
        j4.b().d(new Runnable() { // from class: mark.via.browser.h
            @Override // java.lang.Runnable
            public final void run() {
                DownloadController.t(this.c, view, file, i, str, fl0Var, j, webView);
            }
        });
    }

    public static /* synthetic */ void n(DownloadController downloadController, Fragment fragment, r82 r82Var, Uri uri) {
        downloadController.getClass();
        if (uri == null) {
            return;
        }
        fragment.F().getContentResolver().takePersistableUriPermission(uri, 3);
        r82Var.q(uri.toString());
        downloadController.C();
    }

    public static /* synthetic */ void o(final DownloadController downloadController, final fl0 fl0Var, m22 m22Var) {
        downloadController.getClass();
        int iIntValue = ((Integer) m22Var.a).intValue();
        if (iIntValue == 2) {
            ab2.p(downloadController.c.F(), dc2.H3, mb2.r2);
            return;
        }
        if (iIntValue == 3) {
            ab2.q(downloadController.c.F(), dc2.ta, mb2.r2, dc2.a6, new View.OnClickListener() { // from class: mark.via.browser.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.M(fl0Var);
                }
            });
            return;
        }
        long jI = downloadController.r.i((rl0) m22Var.b);
        if (jI > 0) {
            downloadController.t.k(fl0Var.h());
            tk0.c(downloadController.c.F(), jI);
            ab2.q(downloadController.c.F(), dc2.S3, mb2.R, dc2.Xf, new View.OnClickListener() { // from class: mark.via.browser.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.q.run();
                }
            });
        }
    }

    public static /* synthetic */ void q(DownloadController downloadController, String[][] strArr, Runnable runnable, View view, int i, long j) {
        downloadController.getClass();
        String str = strArr[0][i];
        downloadController.m.A0(str);
        downloadController.s.h(str);
        Context contextF = downloadController.c.F();
        Fragment fragment = downloadController.c;
        ab2.s(contextF, fragment.V0(dc2.v7, fragment.U0(dc2.t), strArr[1][i]), mb2.R);
        runnable.run();
    }

    public static /* synthetic */ m22 r(DownloadController downloadController, fl0 fl0Var, String str) {
        downloadController.getClass();
        rl0 rl0Var = new rl0();
        rl0Var.K(fl0Var.d());
        rl0Var.L(fl0Var.f() == null ? str : fl0Var.f());
        rl0Var.T(fl0Var.h());
        rl0Var.O(true);
        rl0Var.J(fl0Var.e());
        rl0Var.R(fl0Var.c());
        if (downloadController.t.y(fl0Var.h())) {
            rl0Var.F(true);
        }
        rl0Var.Q(90);
        if (URLUtil.isNetworkUrl(rl0Var.t())) {
            rl0Var.x(8);
            HashMap map = new HashMap();
            if (!f53.f(fl0Var.i())) {
                map.put("User-Agent", fl0Var.i());
            }
            if (!f53.f(fl0Var.g())) {
                map.put("Referer", fl0Var.g());
            }
            if (!f53.f(fl0Var.a())) {
                map.put("Authorization", fl0Var.a());
            }
            if (!map.isEmpty()) {
                rl0Var.G(map);
            }
            un0.c(rl0Var);
        } else {
            rl0Var.x(1);
        }
        return m22.a(Integer.valueOf(un0.i(downloadController.c.F(), rl0Var, str)), rl0Var);
    }

    public static /* synthetic */ void t(DownloadController downloadController, View view, File file, int i, String str, fl0 fl0Var, long j, WebView webView) {
        if (!downloadController.c.d1() || view == null || downloadController.c.X0() != view) {
            if (file != null) {
                downloadController.t.z(Uri.fromFile(file).toString());
            }
        } else {
            if (file == null) {
                downloadController.O(i);
                return;
            }
            if (f53.f(str)) {
                str = fl0Var.e();
            }
            if (f53.f(fl0Var.d()) && !f53.f(fl0Var.b())) {
                fl0Var.n(pn0.b(fl0Var.h(), fl0Var.b(), str));
            }
            fl0Var.s(Uri.fromFile(file).toString());
            fl0Var.m(j);
            if (!f53.f(str)) {
                fl0Var.p(str);
            }
            downloadController.L(fl0Var, webView);
        }
    }

    public final String A(String str) {
        Bundle bundleC = xv.d().c("dl");
        if (bundleC == null) {
            return null;
        }
        return bundleC.getString(str);
    }

    public void B(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            ab2.p(this.c.F(), dc2.V0, mb2.r2);
        } else {
            K(new fl0.b().j(str2).e(A(str)).b());
        }
    }

    public final void C() {
        fl0 fl0Var = this.u;
        if (fl0Var == null) {
            return;
        }
        K(fl0Var);
        this.u = null;
    }

    public void D() {
        if (this.r.g()) {
            return;
        }
        this.r.k();
    }

    public boolean E(JSONObject jSONObject) {
        return this.t.x(jSONObject);
    }

    public void F(f5 f5Var, String str, String str2, String str3, String str4, long j) {
        String url;
        int iLastIndexOf;
        String strS;
        if (str != null) {
            url = f5Var.getUrl();
            if (url == null || url.isEmpty() || url.equals(str)) {
                url = f5Var.getReferer();
            }
            if (f5Var.getProgress() >= 100) {
                f5Var.stopLoading();
            }
        } else {
            url = null;
        }
        String strA = A(str);
        if (strA != null && !strA.isEmpty() && (((iLastIndexOf = strA.lastIndexOf(46)) < 0 || iLastIndexOf < strA.length() - 11 || iLastIndexOf == strA.length() - 1) && (strS = t11.s(pn0.b(str, str3, str4))) != null && strS.length() < 10 && !"bin".equals(strS))) {
            strA = strA + "." + strS;
        }
        L(new fl0.b().j(str).k(str2).c(str3).g(str4).i(url).d(j).e(strA).a((String) this.p.apply(sj3.a.g(url))).b(), f5Var);
    }

    public void G(int i) {
        if (i == 0 || !this.r.j()) {
            return;
        }
        tk0.d(this.c.F());
    }

    public void H(WebView webView) {
        this.y.remove(webView);
        this.t.n(webView);
    }

    public void I() {
        if (this.s.g(this.c.F())) {
            return;
        }
        this.q.run();
    }

    public void J(WebView webView, String str) {
        Map map = (Map) this.y.get(webView);
        if (map != null) {
            map.values().removeAll(Collections.singleton(str));
        }
    }

    public void K(fl0 fl0Var) {
        L(fl0Var, (WebView) this.n.get());
    }

    public void L(final fl0 fl0Var, final WebView webView) {
        boolean zA;
        if (FragmentUtils.e(this.c) || fl0Var == null || fl0Var.h() == null) {
            if (fl0Var != null) {
                this.t.z(fl0Var.h());
                return;
            }
            return;
        }
        boolean zStartsWith = fl0Var.h().startsWith("blob:");
        if (zStartsWith || this.t.y(fl0Var.h()) || !this.s.e() || !this.s.a(this.c.f0(), fl0Var.h())) {
            if (Build.VERSION.SDK_INT >= 33 && !s20.g(this.c.F(), "android.permission.POST_NOTIFICATIONS")) {
                try {
                    this.x.a("android.permission.POST_NOTIFICATIONS");
                } catch (Exception e) {
                    he3.j(e);
                }
            }
            if (zStartsWith) {
                if (webView == null) {
                    O(1);
                    return;
                }
                ab2.p(this.c.F(), dc2.Ma, mb2.R);
                if (f53.f(fl0Var.d())) {
                    fl0Var.n(A(fl0Var.h()));
                }
                final View viewX0 = this.c.X0();
                Map map = (Map) this.y.get(webView);
                String str = map != null ? (String) map.get(fl0Var.h()) : null;
                if (lk0.u() && str == null) {
                    O(1);
                    return;
                }
                String strP = this.t.p(this, webView, new ed.a() { // from class: mark.via.browser.l
                    @Override // ed.a
                    public final void a(File file, String str2, long j, int i) {
                        DownloadController.l(this.a, viewX0, fl0Var, webView, file, str2, j, i);
                    }
                });
                if (str == null) {
                    vp3.g(webView, jd.a.b((String) this.o.get(), fl0Var.h(), strP, false, false));
                    return;
                } else {
                    lk0.q(webView, str, "blob", "url", fl0Var.h(), "transfer", strP);
                    return;
                }
            }
            if (fl0Var.h().startsWith("https://wormhole.app/download-stream/")) {
                Fragment fragment = this.c;
                if (webView == null) {
                    ab2.p(fragment.F(), dc2.V0, mb2.r2);
                    return;
                }
                ab2.p(fragment.F(), dc2.Ma, mb2.R);
                x(fl0Var.h(), pn0.b(fl0Var.h(), fl0Var.b(), fl0Var.e()));
                vp3.g(webView, "javascript:(function(){(n=\"__URL__\",fetch(n).then(function(n){return n.blob()}).then(function(n){return new Promise(function(t,e){var o=new FileReader;o.onloadend=function(){t(o.result)};o.onerror=e;o.readAsDataURL(n)})})).then(function(n){window.via.send(\"__SECRET__\",JSON.stringify({action:'downloadResult',url:\"__URL__\",data:n}))}).catch(function(n){});var n})();".replace("__URL__", fl0Var.h()).replace("__SECRET__", (CharSequence) this.o.get()));
                return;
            }
            String strV = this.m.v();
            if (q01.o(strV)) {
                zA = q01.a(this.c.F(), Uri.parse(strV));
            } else {
                int i = Build.VERSION.SDK_INT;
                zA = i >= 29 || i < 23 || s20.g(this.c.F(), "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (zA) {
                nl0.n3(fl0Var).f3(this.c.u0(), null);
            } else {
                M(fl0Var);
            }
        }
    }

    public final void M(final fl0 fl0Var) {
        this.u = null;
        String strV = this.m.v();
        if (q01.o(strV)) {
            this.u = fl0Var;
            final Uri uri = Uri.parse(strV);
            com.tuyafeng.support.dialog.a.m(this.c.F()).l0(this.c.U0(dc2.ta)).P(this.c.U0(dc2.ub)).d0(dc2.U8, new com.tuyafeng.support.dialog.a.c() { // from class: mark.via.browser.n
                @Override // com.tuyafeng.support.dialog.a.c
                public final void a(View view, com.tuyafeng.support.dialog.a.d dVar) {
                    DownloadController.e(this.a, fl0Var, uri, view, dVar);
                }
            }).V(dc2.U0, null).m0();
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 23 || i >= 29) {
            return;
        }
        this.u = fl0Var;
        try {
            this.v.a("android.permission.WRITE_EXTERNAL_STORAGE");
        } catch (Exception e) {
            he3.j(e);
        }
    }

    public void N(final Runnable runnable) {
        final String[][] strArrC = this.s.c(this.c.f0());
        String strD2 = this.m.D2();
        int i = 0;
        if (strD2 != null) {
            int length = strArrC[0].length;
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (strD2.equals(strArrC[0][i3])) {
                    i2 = i3;
                }
            }
            i = i2;
        }
        com.tuyafeng.support.dialog.a.m(this.c.F()).k0(dc2.t).j0(strArrC[1], i, new com.tuyafeng.support.dialog.a.InterfaceC0033a() { // from class: mark.via.browser.m
            @Override // com.tuyafeng.support.dialog.a.InterfaceC0033a
            public final void a(View view, int i4, long j) {
                DownloadController.q(this.a, strArrC, runnable, view, i4, j);
            }
        }).m0();
    }

    public final void O(int i) {
        int i2;
        int i3;
        int i4;
        switch (i) {
            case 1:
                i2 = dc2.t0;
                int i5 = i2;
                i3 = i;
                i4 = i5;
                break;
            case 2:
                i2 = dc2.q0;
                int i6 = i2;
                i3 = i;
                i4 = i6;
                break;
            case 3:
                i2 = dc2.s0;
                int i7 = i2;
                i3 = i;
                i4 = i7;
                break;
            case 4:
                i2 = dc2.u0;
                int i8 = i2;
                i3 = i;
                i4 = i8;
                break;
            case 5:
                i2 = dc2.r0;
                int i9 = i2;
                i3 = i;
                i4 = i9;
                break;
            case 6:
                i2 = dc2.o0;
                int i10 = i2;
                i3 = i;
                i4 = i10;
                break;
            case 7:
                i2 = dc2.p0;
                int i11 = i2;
                i3 = i;
                i4 = i11;
                break;
            default:
                i4 = dc2.v0;
                i3 = 0;
                break;
        }
        Context contextF = this.c.F();
        Fragment fragment = this.c;
        ab2.s(contextF, fragment.V0(dc2.n0, fragment.U0(i4), Integer.valueOf(i3)), mb2.r2);
    }

    public void P() {
        this.s.h(this.m.D2());
    }

    @Override // nl0.a
    public void a(final fl0 fl0Var) {
        if (fl0Var == null || fl0Var.d() == null || fl0Var.h() == null) {
            return;
        }
        String strH = fl0Var.h();
        if (this.t.y(strH)) {
            z(fl0Var);
            return;
        }
        if (URLUtil.isFileUrl(strH)) {
            ab2.p(this.c.F(), dc2.V0, mb2.r2);
            return;
        }
        if (!this.s.f()) {
            this.e.g(strH, new Runnable() { // from class: mark.via.browser.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.z(fl0Var);
                }
            });
            return;
        }
        if (!URLUtil.isNetworkUrl(strH)) {
            ab2.p(this.c.F(), dc2.sb, mb2.r2);
            return;
        }
        long jB = this.s.b(this.c.F(), fl0Var.h(), fl0Var.d(), fl0Var.i(), fl0Var.e());
        Fragment fragment = this.c;
        if (jB > 0) {
            ab2.q(fragment.F(), dc2.S3, mb2.R, dc2.Xf, new View.OnClickListener() { // from class: mark.via.browser.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DownloadController downloadController = this.a;
                    downloadController.s.g(downloadController.c.F());
                }
            });
        } else {
            ab2.p(fragment.F(), dc2.H3, mb2.r2);
        }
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
    public void f(ql1 ql1Var) {
        this.r.f(this.z);
    }

    @Override // defpackage.qf0
    public void i(ql1 ql1Var) {
        this.t.n(this);
    }

    @Override // defpackage.qf0
    public void j(ql1 ql1Var) {
        this.r.d(this.z);
    }

    @Override // defpackage.qf0
    public /* synthetic */ void k(ql1 ql1Var) {
        pf0.a(this, ql1Var);
    }

    public void w(WebView webView, String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("url");
        if (strOptString.startsWith("blob:")) {
            Map map = (Map) this.y.get(webView);
            if (map == null) {
                Map map2 = this.y;
                HashMap map3 = new HashMap();
                map2.put(webView, map3);
                map = map3;
            }
            if (jSONObject.optBoolean("remove")) {
                if (str.equals(map.get(strOptString))) {
                    map.remove(strOptString);
                }
            } else {
                if (map.containsKey(strOptString)) {
                    return;
                }
                map.put(strOptString, str);
            }
        }
    }

    public void x(String str, String str2) {
        if (f53.f(str) || f53.f(str2)) {
            return;
        }
        xv.a().e("dl").f(60).d(str, str2).a();
    }

    public void y(WebView webView, String str, JSONObject jSONObject) {
        Map map;
        String strOptString = jSONObject.optString("url");
        if (!strOptString.startsWith("blob:") || ((map = (Map) this.y.get(webView)) != null && str.equals(map.get(strOptString)))) {
            x(strOptString, jSONObject.optString("name"));
        }
    }

    public final void z(final fl0 fl0Var) {
        if (fl0Var == null || fl0Var.d() == null || fl0Var.h() == null) {
            return;
        }
        final String strV = this.m.v();
        ((c03) nz2.k(new Callable() { // from class: mark.via.browser.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return DownloadController.r(this.c, fl0Var, strV);
            }
        }).r(tk2.c()).n(j4.b()).t(ji2.a(this.c.Y0()))).a(new l20() { // from class: mark.via.browser.p
            @Override // defpackage.l20
            public final void accept(Object obj) {
                DownloadController.o(this.c, fl0Var, (m22) obj);
            }
        }, new qx2());
    }
}
