package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.lifecycle.k;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import mark.via.settings.search.SettingsSearchLocator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class za0 extends zy2 {
    public int[] B0;
    public lb0 r0;
    public r82 s0;
    public FrameLayout t0;
    public FrameLayout u0;
    public RadioGroup v0;
    public WebView x0;
    public int w0 = -1;
    public final int y0 = -14540254;
    public Drawable z0 = null;
    public int A0 = -1;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends xc0 {
        public a() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            int i = za0.this.w0;
            int id = view.getId();
            za0 za0Var = za0.this;
            if (i == id) {
                za0Var.z3(-1);
                za0.this.v0.clearCheck();
            } else {
                za0Var.z3(view.getId());
                za0.this.v0.check(view.getId());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends xc0 {
        public b() {
        }

        @Override // defpackage.xc0
        public void a(View view) {
            View viewX0 = za0.this.X0();
            if (viewX0 != null) {
                final View viewFindViewById = viewX0.findViewById(ub2.H0);
                nm3.c(viewFindViewById).a(0.0f).h(-100.0f).d(240L).i(new Runnable() { // from class: ab0
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewFindViewById.setVisibility(8);
                    }
                }).f();
            }
            za0.this.s0.p1("about:home");
            xh3.e().o(true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d extends ViewOutlineProvider {
        public d() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), s20.d(za0.this.F(), kb2.s));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A3() {
        WebView webView = this.x0;
        if (webView == null || webView.getParent() == null) {
            return;
        }
        final String strD = this.s0.d();
        File file = (strD == null || strD.isEmpty()) ? null : new File(strD);
        if (file == null || !file.exists()) {
            int iY = this.s0.Y();
            if (iY == -1) {
                iY = e00.a(F(), fb2.c);
            }
            this.z0 = new ColorDrawable(iY);
            this.A0 = -1;
            B3();
            return;
        }
        final String strB = ma.b(F());
        final boolean zExists = new File(strB).exists();
        final int iO = sn3.o(F());
        final int iM = sn3.m(F());
        ((as1) pr1.i(new Callable() { // from class: na0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return za0.a3(this.c, zExists, strB, strD, iO, iM);
            }
        }).o(tk2.c()).l(j4.b()).q(ji2.a(Y0()))).a(new l20() { // from class: oa0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                za0.Z2(this.c, (zw) obj);
            }
        }, new c73());
        if (zExists) {
            return;
        }
        l7.b(new Runnable() { // from class: pa0
            @Override // java.lang.Runnable
            public final void run() {
                ma.c(this.c.F(), strD);
            }
        });
    }

    public static /* synthetic */ void Y2(za0 za0Var) {
        sn3.K(za0Var.v0, za0Var.u3());
        za0Var.u0.setVisibility(8);
    }

    public static /* synthetic */ void Z2(za0 za0Var, zw zwVar) {
        za0Var.z0 = zwVar;
        za0Var.A0 = -1;
        za0Var.B3();
    }

    public static /* synthetic */ zw a3(za0 za0Var, boolean z, String str, String str2, int i, int i2) {
        za0Var.getClass();
        Bitmap bitmapDecodeFile = z ? BitmapFactory.decodeFile(str) : xc.c(str2, i, i2);
        if (bitmapDecodeFile != null) {
            return new zw(za0Var.O0(), bitmapDecodeFile);
        }
        return null;
    }

    public static /* synthetic */ boolean i3(View view, MotionEvent motionEvent) {
        return true;
    }

    public static List r3(Context context) {
        ex2 ex2Var = new ex2(context, za0.class, dc2.Uc);
        ex2Var.b(ub2.S0, dc2.vd, new String[0]);
        ex2Var.b(ub2.T0, dc2.wd, new String[0]);
        ex2Var.b(ub2.Q0, dc2.qd, new String[0]);
        ex2Var.b(ub2.R0, dc2.f5, new String[0]);
        ex2Var.b(ub2.P0, dc2.Oc, new String[0]);
        return ex2Var.f();
    }

    private void w3() {
        t93.n(F(), this.B0);
    }

    private void x3() {
        this.B0 = t93.o(F());
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void A1() {
        super.A1();
        w3();
    }

    public final void B3() {
        WebView webView = this.x0;
        if (webView == null) {
            return;
        }
        if (this.z0 == null) {
            nm3.a0(webView, new ColorDrawable(e00.a(F(), fb2.c)));
            return;
        }
        int i = sn3.y(this.s0.Y()) ? 128 : 64;
        if (!this.s0.e()) {
            i = 0;
        }
        int iMax = Math.max(i, (int) ((this.r0.k().b() / 100.0f) * 255.0f));
        if (this.A0 == iMax) {
            return;
        }
        this.A0 = iMax;
        nm3.a0(this.x0, new LayerDrawable(new Drawable[]{this.z0, new ColorDrawable(Color.argb(iMax, 0, 0, 0))}));
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        WebView webView = this.x0;
        if (webView != null) {
            webView.onPause();
        }
        super.J1();
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void O1() {
        WebView webView = this.x0;
        if (webView != null) {
            webView.onResume();
        }
        super.O1();
    }

    @Override // androidx.fragment.app.Fragment
    public void P1(Bundle bundle) {
        bundle.putInt("custom_section", this.w0);
        super.P1(bundle);
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        x3();
        t93.u(F(), -14540254);
        t93.t(F(), e00.a(F(), fb2.d));
        sn3.K(this.o0, new ColorDrawable(-14540254));
        this.t0 = (FrameLayout) view.findViewById(ub2.Y);
        this.u0 = (FrameLayout) view.findViewById(ub2.Z);
        RadioGroup radioGroup = (RadioGroup) view.findViewById(ub2.U0);
        this.v0 = radioGroup;
        radioGroup.check(this.w0);
        this.v0.setClipToPadding(true);
        t93.f(this.o0, null, this.v0);
        sn3.K(this.v0, u3());
        sn3.K(this.u0, u3());
        int childCount = this.v0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RadioButton radioButton = (RadioButton) this.v0.getChildAt(i);
            od3.d(radioButton);
            radioButton.setOnClickListener(new a());
        }
        t3();
        ((ax1) ed1.d(F()).E(j4.b()).N(ji2.a(Y0()))).a(new l20() { // from class: la0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.x0.loadUrl((String) obj);
            }
        }, new c73());
        this.r0.e.g(Y0(), new fx1() { // from class: qa0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.v3();
            }
        });
        this.r0.g.g(Y0(), new fx1() { // from class: ra0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.A3();
            }
        });
        this.r0.i.g(Y0(), new fx1() { // from class: sa0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.x0.clearCache(false);
            }
        });
        this.r0.k.g(Y0(), new fx1() { // from class: ta0
            @Override // defpackage.fx1
            public final void a(Object obj) {
                this.a.z3(-1);
            }
        });
        this.x0.post(new Runnable() { // from class: ua0
            @Override // java.lang.Runnable
            public final void run() {
                this.c.A3();
            }
        });
        Bundle bundleT0 = t0();
        if (SettingsSearchLocator.c(bundleT0) && bundle == null) {
            int i2 = bundleT0.getInt("settings_search_section", bundleT0.getInt("settings_search_target"));
            if (!bundleT0.containsKey("settings_search_section")) {
                bundleT0.remove("settings_search_target");
            }
            this.v0.check(i2);
            z3(i2);
        } else if (this.w0 != -1) {
            this.u0.setVisibility(0);
        }
        if ("about:home".equals(this.s0.o())) {
            view.findViewById(ub2.H0).setVisibility(8);
        } else {
            view.findViewById(ub2.H0).setVisibility(0);
            view.findViewById(ub2.o2).setOnClickListener(new b());
        }
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(yb2.j, viewGroup, false);
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        qe3.a(pe3Var, dc2.Uc);
        pe3Var.setBackgroundColor(-14540254);
        pe3Var.setContentColor(-1);
    }

    public final WebResourceResponse s3() {
        WebResourceResponse webResourceResponse = null;
        try {
            WebResourceResponse webResourceResponse2 = new WebResourceResponse("text/css", "UTF-8", new BufferedInputStream(new FileInputStream(new File(F().getFilesDir(), "homepage.css").getAbsolutePath())));
            try {
                HashMap map = new HashMap();
                map.put("Cache-Control", "no-cache");
                map.put("Access-Control-Allow-Origin", "*");
                map.put("Content-Type", "text/css");
                webResourceResponse2.setResponseHeaders(map);
                return webResourceResponse2;
            } catch (FileNotFoundException e) {
                e = e;
                webResourceResponse = webResourceResponse2;
                e.printStackTrace();
                return webResourceResponse;
            }
        } catch (FileNotFoundException e2) {
            e = e2;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void t1(Bundle bundle) {
        super.t1(bundle);
        if (bundle != null) {
            this.w0 = bundle.getInt("custom_section", -1);
        }
        this.r0 = (lb0) new k(this).a(lb0.class);
        this.s0 = sg1.j();
        xh3.e().m(true).l(true);
    }

    public final void t3() {
        WebView webView = new WebView(F());
        this.x0 = webView;
        this.t0.addView(webView);
        this.x0.setOnTouchListener(new View.OnTouchListener() { // from class: va0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return za0.i3(view, motionEvent);
            }
        });
        this.x0.setHorizontalScrollBarEnabled(false);
        this.x0.setVerticalScrollBarEnabled(false);
        this.x0.setBackgroundColor(0);
        this.x0.setScaleX(0.95f);
        this.x0.setScaleY(0.95f);
        this.x0.setClickable(false);
        this.x0.setFocusable(false);
        WebSettings settings = this.x0.getSettings();
        uu.p(settings);
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(2);
        settings.setAllowContentAccess(true);
        settings.setAllowFileAccess(true);
        settings.setAllowFileAccessFromFileURLs(true);
        this.x0.setWebViewClient(new c());
        this.x0.setOutlineProvider(new d());
        this.x0.setClipToOutline(true);
    }

    public final Drawable u3() {
        return new v20(e00.a(F(), fb2.d), xd3.e(F()), 0.0f);
    }

    public final void v3() {
        B3();
        ((ax1) ed1.d(F()).E(j4.b()).N(ji2.a(Y0()))).a(new l20() { // from class: wa0
            @Override // defpackage.l20
            public final void accept(Object obj) {
                this.c.x0.reload();
            }
        }, new c73());
    }

    @Override // androidx.fragment.app.Fragment
    public void y1() {
        xh3.e().m(true);
        this.t0.removeAllViews();
        vp3.a(this.x0);
        this.x0 = null;
        super.y1();
    }

    public final Bundle y3(int i) {
        Bundle bundleT0 = t0();
        if (bundleT0 == null || bundleT0.getInt("settings_search_section", -1) != i) {
            return null;
        }
        return new Bundle(bundleT0);
    }

    public final void z3(int i) {
        Class cls;
        FrameLayout frameLayout = this.u0;
        if (i == -1) {
            if (frameLayout.getVisibility() == 0) {
                nm3.c(this.u0).h(this.u0.getHeight()).i(new Runnable() { // from class: xa0
                    @Override // java.lang.Runnable
                    public final void run() {
                        za0.Y2(this.c);
                    }
                }).d(200L).e(xd3.c()).f();
            }
            this.w0 = i;
            return;
        }
        if (frameLayout.getVisibility() == 8) {
            nm3.c(this.u0).h(0.0f).j(new Runnable() { // from class: ya0
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.u0.setVisibility(0);
                }
            }).i(new Runnable() { // from class: ma0
                @Override // java.lang.Runnable
                public final void run() {
                    za0 za0Var = this.c;
                    za0Var.v0.setBackgroundColor(e00.a(za0Var.F(), fb2.d));
                }
            }).d(200L).e(xd3.c()).f();
        }
        if (i == ub2.S0) {
            cls = xp1.class;
        } else if (i == ub2.Q0) {
            cls = ja.class;
        } else if (i == ub2.R0) {
            cls = fz0.class;
        } else if (i == ub2.T0) {
            cls = tr2.class;
        } else {
            cls = i == ub2.P0 ? qw2.class : null;
        }
        if (cls == null) {
            return;
        }
        this.w0 = i;
        u0().q().u(ub2.Z, cls, y3(i), null).i();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends WebViewClient {
        public c() {
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            if (webResourceRequest.getUrl().toString().endsWith("homepage.css")) {
                return za0.this.s3();
            }
            return null;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            if (str != null && str.endsWith("homepage.css")) {
                return za0.this.s3();
            }
            return null;
        }
    }

    @Override // defpackage.zy2
    public void Q2() {
    }
}
