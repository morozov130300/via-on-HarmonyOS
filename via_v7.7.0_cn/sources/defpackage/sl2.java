package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.UUID;
import mark.via.browser.ReadModeController;
import mark.via.browser.d;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class sl2 extends g5 {
    public final boolean a = !lk0.u();
    public final d b;
    public final String c;
    public final ReadModeController d;
    public final d22 e;

    public sl2(d dVar, jb3 jb3Var, String str, ReadModeController readModeController) {
        this.b = dVar;
        this.c = str;
        this.d = readModeController;
        this.e = new d22(dVar.o0, dVar.p0, jb3Var, str);
    }

    public static /* synthetic */ void J(sl2 sl2Var, final WebView webView, int i, d22.a aVar, final lk0 lk0Var, final String str, boolean z, final JSONArray jSONArray) {
        if (sl2Var.b.X0() == null) {
            return;
        }
        sl2Var.T(webView, i, aVar, lk0Var, str, z ? new Runnable() { // from class: ol2
            @Override // java.lang.Runnable
            public final void run() {
                lk0Var.g(webView, str, jSONArray);
            }
        } : null);
    }

    public static /* synthetic */ void K(String str, lk0 lk0Var, WebView webView) {
        if (str == null || str.equals(lk0Var.i)) {
            webView.setVisibility(0);
        }
    }

    public static /* synthetic */ void L(sl2 sl2Var, f5 f5Var, String str, lk0 lk0Var) {
        sl2Var.getClass();
        String strS = S(f5Var);
        if (strS != null) {
            sj3 sj3Var = sj3.a;
            if (sj3Var.g(strS).isEmpty() || !sj3Var.f(str).equals(sj3Var.f(strS))) {
                return;
            }
            lk0Var.h = sl2Var.e.b(f5Var.getContext(), strS);
            lk0.l(f5Var, sl2Var.c, lk0Var.h);
        }
    }

    public static /* synthetic */ void N(final sl2 sl2Var, final WebView webView, final int i) {
        final lk0 lk0VarI;
        final d22.a aVar;
        sl2Var.getClass();
        final String strS = S(webView);
        if (strS == null) {
            return;
        }
        sj3 sj3Var = sj3.a;
        final String strG = sj3Var.g(strS);
        if (strG.isEmpty() || (aVar = (lk0VarI = lk0.i(webView)).h) == null || !aVar.g.equals(sj3Var.f(strS))) {
            return;
        }
        if (i == 1) {
            lk0VarI.c = UUID.randomUUID().toString();
        } else if (i == 4) {
            j2.a.g(new n4(webView), sl2Var.c);
        }
        final jb3.a aVar2 = new jb3.a() { // from class: pl2
            @Override // jb3.a
            public final void a(String str) {
                vp3.g(webView, str);
            }
        };
        sl2Var.T(webView, i, aVar, lk0VarI, null, new Runnable() { // from class: ql2
            @Override // java.lang.Runnable
            public final void run() {
                sl2 sl2Var2 = this.c;
                d22.a aVar3 = aVar;
                String str = strS;
                String str2 = strG;
                int i2 = i;
                lk0 lk0Var = lk0VarI;
                jb3.a aVar4 = aVar2;
                sl2Var2.e.a(aVar3, str, str2, i2, true, lk0Var.c, aVar4, aVar4);
            }
        });
    }

    public static String S(WebView webView) {
        if (!webView.getSettings().getJavaScriptEnabled()) {
            return null;
        }
        String url = webView.getUrl();
        if (TextUtils.isEmpty(url) || sj3.a.m(url)) {
            return null;
        }
        return url;
    }

    public static boolean V(int i) {
        return i == 1 || i == 2 || i == 4;
    }

    @Override // defpackage.g5
    public void F(f5 f5Var) {
        if (this.a) {
            return;
        }
        lk0 lk0VarI = lk0.i(f5Var);
        lk0VarI.h = this.e.b(f5Var.getContext(), f5Var.getUrl());
        lk0VarI.k(f5Var, this.c);
    }

    public final void Q(WebView webView) {
        String strV0 = this.b.p0.V0();
        if (TextUtils.isEmpty(strV0)) {
            return;
        }
        vp3.g(webView, g41.a(webView.getContext(), "/" + strV0));
    }

    public String R(final WebView webView, final lk0 lk0Var, String str, final int i, boolean z, final boolean z2, final String str2) {
        final JSONArray jSONArray;
        String str3 = str2;
        final d22.a aVar = lk0Var.h;
        if (aVar != null && V(i)) {
            sj3 sj3Var = sj3.a;
            if (sj3Var.u(str)) {
                String strG = sj3Var.g(str);
                if (strG.isEmpty()) {
                    return "null";
                }
                final JSONArray jSONArray2 = new JSONArray();
                final JSONArray jSONArray3 = new JSONArray();
                this.e.a(aVar, str, strG, i, z, null, new jb3.a() { // from class: ml2
                    @Override // jb3.a
                    public final void a(String str4) {
                        jSONArray2.put(str4);
                    }
                }, new jb3.a() { // from class: ml2
                    @Override // jb3.a
                    public final void a(String str4) {
                        jSONArray3.put(str4);
                    }
                });
                if (lk0Var.h != null && (!z || str3.equals(lk0Var.i))) {
                    if (z && (z2 || i != 1 || aVar.d)) {
                        jSONArray = jSONArray2;
                        str3 = str2;
                        lk0Var.o(str3, new Runnable() { // from class: nl2
                            @Override // java.lang.Runnable
                            public final void run() {
                                sl2.J(this.c, webView, i, aVar, lk0Var, str2, z2, jSONArray);
                            }
                        });
                    } else {
                        jSONArray = jSONArray2;
                    }
                    if (z && jSONArray3.length() > 0) {
                        lk0Var.n(str3, i, jSONArray3);
                    }
                    return new JSONArray().put(z2 ? new JSONArray() : jSONArray).put(jSONArray3).toString();
                }
            }
        }
        return "null";
    }

    public final void T(final WebView webView, int i, d22.a aVar, final lk0 lk0Var, final String str, Runnable runnable) {
        if (i == 4) {
            this.d.m(webView);
        }
        if (runnable != null) {
            runnable.run();
        }
        if (i == 2) {
            this.d.u(webView);
        }
        if (i == 1 && aVar.d) {
            webView.postDelayed(new Runnable() { // from class: rl2
                @Override // java.lang.Runnable
                public final void run() {
                    sl2.K(str, lk0Var, webView);
                }
            }, 300L);
        }
    }

    public void U(final WebView webView, final int i) {
        if (this.a && V(i)) {
            l7.d(this.b, new Runnable() { // from class: ll2
                @Override // java.lang.Runnable
                public final void run() {
                    sl2.N(this.c, webView, i);
                }
            });
        }
    }

    @Override // defpackage.g5
    public void o(f5 f5Var, String str) {
        if (to3.k(f5Var.getContext(), str)) {
            Q(f5Var);
        }
    }

    @Override // defpackage.g5
    public void p(final f5 f5Var, final String str, Bitmap bitmap) {
        final lk0 lk0VarI = lk0.i(f5Var);
        lk0VarI.t(lk0.m(f5Var) ? this.e.b(f5Var.getContext(), str) : null);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ((str.startsWith("http://") || str.startsWith("https://")) && str.endsWith(".user.js")) {
            new mo2(this.b).l(str);
        }
        if (to3.k(f5Var.getContext(), str)) {
            Q(f5Var);
        } else if (this.a) {
            lk0VarI.p(new Runnable() { // from class: kl2
                @Override // java.lang.Runnable
                public final void run() {
                    sl2.L(this.c, f5Var, str, lk0VarI);
                }
            });
        }
    }
}
