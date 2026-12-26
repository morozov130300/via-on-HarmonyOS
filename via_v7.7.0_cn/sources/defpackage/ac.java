package defpackage;

import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ac extends g5 {
    public static final int d = ub2.m1;
    public static final int e = ub2.p1;
    public static final int f = sn3.j();
    public static final int g = sn3.j();
    public static final int h = sn3.j();
    public final o03 a;
    public final r82 b;
    public final a c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        boolean B(View view, MotionEvent motionEvent);

        mb3 K(WebView webView);

        boolean L();

        void X(f5 f5Var, String str);

        void a0(i1 i1Var, String str);

        boolean k(f5 f5Var, String str);

        lu1 m(WebView webView);

        void p(f5 f5Var, String str, String str2, String str3, String str4, long j);
    }

    public ac(o03 o03Var, r82 r82Var, a aVar) {
        this.a = o03Var;
        this.b = r82Var;
        this.c = aVar;
    }

    public static /* synthetic */ void K(ac acVar, f5 f5Var, String str) {
        acVar.getClass();
        f5Var.stopLoading();
        acVar.D(f5Var, str);
        f5Var.setReferer(f5Var.getReferer());
        f5Var.loadUrl(str);
    }

    public static /* synthetic */ boolean L(ac acVar, View view) {
        a aVar = acVar.c;
        return aVar != null && aVar.L();
    }

    public static /* synthetic */ boolean M(ac acVar, View view, MotionEvent motionEvent) {
        a aVar = acVar.c;
        return aVar != null && aVar.B(view, motionEvent);
    }

    public static boolean P(qj3 qj3Var) {
        return (qj3Var.c() == null || qj3Var.c().isForMainFrame()) ? false : true;
    }

    @Override // defpackage.g5
    public void D(f5 f5Var, String str) {
        Q(f5Var);
        int i = e;
        String str2 = (String) f5Var.getTag(i);
        WebSettings settings = f5Var.getSettings();
        so3 so3VarF2 = this.b.f2();
        boolean z = false;
        if (str != null && sj3.a.m(str)) {
            if ("f".equals(str2)) {
                return;
            }
            f5Var.setBackgroundColor(0);
            settings.setLoadsImagesAutomatically(true);
            settings.setBlockNetworkImage(false);
            settings.setJavaScriptEnabled(true);
            R(f5Var, this.b.B1());
            settings.setTextZoom(100);
            f5Var.setTag(i, "f");
            return;
        }
        String strF = sj3.a.f(str);
        g03 g03VarG = this.a.g(strF);
        boolean z2 = (strF.isEmpty() || g03VarG == null || !g03VarG.s()) ? false : true;
        if (!z2) {
            strF = this.b.M0();
        }
        if (strF.equals(str2)) {
            return;
        }
        if (z2) {
            R(f5Var, tk3.c(g03VarG.j() == -1000 ? this.b.h0() : g03VarG.j(), g03VarG.j() == -1000 ? this.b.H(null) : g03VarG.c(null), this.b.Q1(), g03VarG.p(so3VarF2.l()) && g03VarG.j() == -1000, this.b.Q(), this.b.a2()));
            settings.setJavaScriptEnabled(g03VarG.z(so3VarF2.t()));
            boolean zX = g03VarG.x(so3VarF2.D());
            settings.setLoadsImagesAutomatically(zX);
            settings.setBlockNetworkImage(!zX);
            settings.setTextZoom(g03VarG.i(this.b.B0()));
        } else {
            R(f5Var, this.b.B1());
            settings.setJavaScriptEnabled(so3VarF2.t());
            settings.setLoadsImagesAutomatically(so3VarF2.D());
            settings.setBlockNetworkImage(!so3VarF2.D());
            settings.setTextZoom(this.b.B0());
        }
        f5Var.setTag(i, strF);
        if (this.b.e() && (this.b.L2() || this.b.J0())) {
            z = true;
        }
        f5Var.setBackgroundColor(s20.b(f5Var.getContext(), z ? ib2.c : ib2.b));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x00a3  */
    @Override // defpackage.g5
    public void F(final f5 f5Var) {
        String string;
        vp3.f(f5Var);
        uu.p(f5Var.getSettings());
        f5Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        ce3.g(f5Var);
        if (Build.VERSION.SDK_INT >= 26) {
            f5Var.setImportantForAutofill(1);
        }
        f5Var.setScrollBarSize(s20.d(f5Var.getContext(), kb2.l));
        f5Var.setDownloadListener(new DownloadListener() { // from class: vb
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                this.a.c.p(f5Var, str, str2, str3, str4, j);
            }
        });
        f5Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: wb
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return ac.L(this.a, view);
            }
        });
        f5Var.setOnTouchListener(new View.OnTouchListener() { // from class: xb
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ac.M(this.a, view, motionEvent);
            }
        });
        f5Var.removeJavascriptInterface("searchBoxJavaBridge_");
        f5Var.removeJavascriptInterface("accessibility");
        f5Var.removeJavascriptInterface("accessibilityTraversal");
        f5Var.addJavascriptInterface(this.c.m(f5Var), "via");
        f5Var.addJavascriptInterface(this.c.K(f5Var), "via_gm");
        ArrayList arrayList = new ArrayList();
        String strC = sg1.o().c();
        if (strC == null) {
            string = "Web search";
        } else {
            int identifier = f5Var.getContext().getResources().getIdentifier("websearch", "string", strC);
            if (identifier <= 0) {
                identifier = f5Var.getContext().getResources().getIdentifier("websearch", "string", "android");
            }
            if (identifier > 0) {
                string = f5Var.getContext().getString(identifier);
            } else {
                string = "Web search";
            }
        }
        arrayList.add(new i1(0, string, 1));
        arrayList.add(new i1(0, f5Var.getContext().getString(dc2.tc), 1));
        arrayList.add(new i1(f, f5Var.getContext().getString(dc2.rc)));
        arrayList.add(new i1(g, f5Var.getContext().getString(dc2.A5)));
        f5Var.setActionItems(arrayList);
        final a aVar = this.c;
        Objects.requireNonNull(aVar);
        f5Var.setOnActionItemClickListener(new sy1() { // from class: yb
            @Override // defpackage.sy1
            public final void a(i1 i1Var, String str) {
                aVar.a0(i1Var, str);
            }
        });
        ce3.i(f5Var);
        N(f5Var.getSettings());
    }

    @Override // defpackage.g5
    public boolean I(f5 f5Var, qj3 qj3Var) {
        if (P(qj3Var)) {
            return false;
        }
        String strB = qj3Var.b();
        boolean zD = qj3Var.d();
        if (strB == null) {
            return (zD || O(strB)) ? false : true;
        }
        if (f5Var.getTag(d) != null) {
            return false;
        }
        boolean zO = !zD;
        String url = f5Var.getUrl();
        boolean zK = to3.k(f5Var.getContext(), strB);
        if (zK != to3.k(f5Var.getContext(), url)) {
            return true;
        }
        if (zK) {
            return false;
        }
        if (!zD) {
            int iLastIndexOf = strB.lastIndexOf(35);
            int iLastIndexOf2 = url == null ? -1 : url.lastIndexOf(35);
            if (url != null && (iLastIndexOf >= 0 || iLastIndexOf2 >= 0)) {
                if (iLastIndexOf < 0) {
                    iLastIndexOf = strB.length();
                }
                if (iLastIndexOf2 < 0) {
                    iLastIndexOf2 = url.length();
                }
                if (iLastIndexOf == iLastIndexOf2 && strB.regionMatches(0, url, 0, iLastIndexOf)) {
                    zO = false;
                }
            }
            if (zO && !O(strB)) {
                zO = O(url);
            }
            if (zO && uu.K(url)) {
                return false;
            }
        }
        return zO;
    }

    public final void N(WebSettings webSettings) {
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        if (np3.a("WEB_AUTHENTICATION")) {
            hp3.f(webSettings, 2);
        } else {
            he3.a("Web Auth is disabled", new Object[0]);
        }
    }

    public final boolean O(String str) {
        String strF = sj3.a.f(str);
        g03 g03VarG = this.a.g(strF);
        if (g03VarG != null && g03VarG.s() && g03VarG.w()) {
            return g03VarG.v(true);
        }
        return this.b.f2().p() && uu.J(strF);
    }

    public final void Q(f5 f5Var) {
        WebSettings settings = f5Var.getSettings();
        so3 so3VarF2 = this.b.f2();
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 29) {
            boolean z2 = this.b.e() && this.b.V();
            if (np3.a("ALGORITHMIC_DARKENING")) {
                hp3.c(settings, z2);
            } else if (np3.a("FORCE_DARK")) {
                hp3.d(settings, z2 ? 2 : 0);
            }
        }
        settings.setSupportMultipleWindows(so3VarF2.w());
        settings.setGeolocationEnabled(true);
        settings.setCacheMode(-1);
        try {
            if (so3VarF2.m()) {
                f5Var.h(1);
            } else {
                f5Var.j(1);
            }
            if (so3VarF2.y()) {
                f5Var.h(4);
            } else {
                f5Var.j(4);
            }
            if (this.b.h()) {
                f5Var.setAcceptLanguageLocales(ro1.f());
            } else {
                f5Var.setAcceptLanguageLocales(null);
            }
        } catch (Exception unused) {
        }
        boolean zJ = so3VarF2.j();
        CookieManager.getInstance().setAcceptCookie(zJ);
        CookieManager cookieManager = CookieManager.getInstance();
        if (zJ && so3VarF2.z()) {
            z = true;
        }
        cookieManager.setAcceptThirdPartyCookies(f5Var, z);
        WebView.setWebContentsDebuggingEnabled(so3VarF2.C());
    }

    public final void R(f5 f5Var, String str) {
        boolean z;
        uj3.c cVarG;
        String str2 = "Linux";
        WebSettings settings = f5Var.getSettings();
        settings.setUserAgentString(str);
        if (Build.VERSION.SDK_INT < 24 || !np3.a("USER_AGENT_METADATA")) {
            return;
        }
        String userAgentString = settings.getUserAgentString();
        uj3 uj3VarA = (uj3) f5Var.getTag(ub2.j1);
        String str3 = null;
        if (uj3VarA == null) {
            try {
                uj3 uj3VarB = hp3.b(settings);
                ArrayList arrayList = new ArrayList();
                for (uj3.b bVar : uj3VarB.d()) {
                    if (!"Android WebView".equals(bVar.a())) {
                        arrayList.add(bVar);
                    }
                }
                String strF = uj3VarB.f();
                uj3VarA = new uj3.c(uj3VarB).d(arrayList).f((strF == null || strF.trim().isEmpty()) ? null : strF.trim()).a();
                f5Var.setTag(ub2.j1, uj3VarA);
            } catch (UnsupportedOperationException e2) {
                he3.c(e2, "WebView does not support updating user-agent metadata", new Object[0]);
                return;
            }
        }
        if (userAgentString != null && !userAgentString.isEmpty() && !userAgentString.contains("Android")) {
            if (!userAgentString.contains("Windows")) {
                if (userAgentString.contains("iPhone")) {
                    str3 = "Mobile";
                    z = true;
                    str2 = "iOS";
                } else {
                    if (userAgentString.contains("iPad")) {
                        str3 = "Tablet";
                        str2 = "iOS";
                    } else if (userAgentString.contains("Macintosh")) {
                        str2 = "macOS";
                    } else if (!userAgentString.contains("Linux")) {
                        str2 = "Unknown";
                    }
                    z = false;
                }
                cVarG = new uj3.c(uj3VarA).i(str2).g(z);
                if (str3 != null && np3.a("USER_AGENT_METADATA_FORM_FACTORS")) {
                    cVarG.e(Collections.singletonList(str3));
                }
                hp3.e(settings, cVarG.a());
                return;
            }
            str2 = "Windows";
            str3 = "Desktop";
            z = false;
            cVarG = new uj3.c(uj3VarA).i(str2).g(z);
            if (str3 != null) {
                cVarG.e(Collections.singletonList(str3));
            }
            hp3.e(settings, cVarG.a());
            return;
        }
        hp3.e(settings, uj3VarA);
    }

    @Override // defpackage.g5
    public boolean c(ConsoleMessage consoleMessage) {
        return true;
    }

    @Override // defpackage.g5
    public boolean d(String str, int i, String str2) {
        return true;
    }

    @Override // defpackage.g5
    public boolean n(final f5 f5Var, qj3 qj3Var) {
        g03 g03VarG;
        final String strB = qj3Var.b();
        if (f5Var != null) {
            int i = d;
            if (f5Var.getTag(i) != null) {
                sj3 sj3Var = sj3.a;
                if (sj3Var.u(strB)) {
                    if (P(qj3Var) || (g03VarG = this.a.g(sj3Var.f(strB))) == null || !g03VarG.k()) {
                        return false;
                    }
                    f5Var.setTag(i, null);
                    f5Var.postDelayed(new Runnable() { // from class: zb
                        @Override // java.lang.Runnable
                        public final void run() {
                            ac.K(this.c, f5Var, strB);
                        }
                    }, 20L);
                    return true;
                }
            }
        }
        if (P(qj3Var)) {
            gl1 gl1Var = gl1.a;
            if (gl1Var.d(strB) != null || gl1Var.a(strB) != null) {
                return true;
            }
        }
        return this.c.k(f5Var, strB);
    }

    @Override // defpackage.g5
    public void s(f5 f5Var, qj3 qj3Var) {
        if (P(qj3Var)) {
            return;
        }
        String strB = qj3Var.b();
        int i = d;
        boolean z = f5Var.getTag(i) != null;
        f5Var.setTag(i, null);
        if (!z && qj3Var.d()) {
            String url = f5Var.getUrl();
            o03 o03Var = this.a;
            sj3 sj3Var = sj3.a;
            g03 g03VarG = o03Var.g(sj3Var.f(url));
            g03 g03VarG2 = this.a.g(sj3Var.f(strB));
            if (g03VarG != null && g03VarG.s() && ((g03VarG2 == null || !g03VarG2.s()) && (g03VarG.j() != -1 || g03VarG.p(false)))) {
                strB = url;
            }
        }
        D(f5Var, strB);
    }

    @Override // defpackage.g5
    public boolean w(f5 f5Var, int i, String str, String str2) {
        if (Build.VERSION.SDK_INT >= 37 && str != null && (str.contains("ERR_LOCAL_NETWORK_PERMISSION_MISSING") || (str.contains("CONNECTION_ABORTED") && sj3.a.s(str2)))) {
            this.c.X(f5Var, str2);
            return true;
        }
        if (i != -10) {
            return false;
        }
        this.c.k(f5Var, str2);
        return true;
    }
}
