package defpackage;

import android.R;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class dq3 extends zy2 {
    public pe3 r0;
    public WebView s0;
    public u33 t0;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends WebChromeClient {
        public a() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            dq3.this.t0.f(i);
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            dq3.this.r0.setTitle(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b3() {
        super.R2();
    }

    public static Bundle c3(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("title", str2);
        bundle.putString("url", str);
        return bundle;
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void A1() {
        WebView webView = this.s0;
        if (webView != null) {
            webView.destroy();
            this.s0 = null;
        }
        super.A1();
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void J1() {
        vp3.h(this.s0);
        super.J1();
    }

    @Override // defpackage.pb, androidx.fragment.app.Fragment
    public void O1() {
        super.O1();
        vp3.i(this.s0);
    }

    @Override // defpackage.zy2
    public void R2() {
        WebView webView = this.s0;
        if (webView == null || !webView.canGoBack()) {
            super.R2();
        } else {
            this.s0.goBack();
        }
    }

    @Override // defpackage.zy2, androidx.fragment.app.Fragment
    public void S1(View view, Bundle bundle) {
        super.S1(view, bundle);
        String string = t0() == null ? null : t0().getString("url");
        if (string == null || string.isEmpty()) {
            I0().e1();
            return;
        }
        this.s0.setWebChromeClient(new a());
        this.s0.setWebViewClient(new b());
        vp3.f(this.s0);
        WebSettings settings = this.s0.getSettings();
        uu.p(settings);
        settings.setCacheMode(-1);
        settings.setLoadWithOverviewMode(false);
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        ce3.g(this.s0);
        this.s0.setHorizontalScrollBarEnabled(false);
        this.s0.loadUrl(string);
        qe3.b(this.r0, t0() == null ? U0(dc2.rf) : t0().getString("title"));
    }

    @Override // defpackage.zy2
    public View V2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        this.s0 = new WebView(F());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.bottomMargin = s20.d(F(), kb2.L);
        ProgressBar progressBar = new ProgressBar(F(), null, R.attr.progressBarStyleHorizontal);
        progressBar.setBackgroundColor(0);
        progressBar.setProgress(0);
        progressBar.setMax(100);
        progressBar.setIndeterminate(false);
        progressBar.setProgressDrawable(xd3.C(progressBar.getContext()));
        TextView textView = new TextView(F());
        textView.setBackgroundResource(mb2.d);
        textView.setText(dc2.U8);
        textView.setTextColor(xd3.m(F()));
        textView.setGravity(17);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextSize(0, xd3.w(F()));
        textView.setOnClickListener(new View.OnClickListener() { // from class: cq3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.b3();
            }
        });
        FrameLayout frameLayout = new FrameLayout(F());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(this.s0, layoutParams);
        frameLayout.addView(progressBar, new FrameLayout.LayoutParams(-1, sn3.f(F(), 2.0f)));
        frameLayout.addView(textView, new FrameLayout.LayoutParams(-1, s20.d(F(), kb2.L), 80));
        this.t0 = new u33(progressBar);
        return frameLayout;
    }

    @Override // defpackage.zy2
    public void W2(pe3 pe3Var) {
        super.W2(pe3Var);
        this.r0 = pe3Var;
    }

    @Override // defpackage.zy2
    public boolean l() {
        WebView webView = this.s0;
        return webView == null || !webView.canGoBack();
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends WebViewClient {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            dq3.this.t0.f(100);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            dq3.this.t0.f(0);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            String string = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? null : webResourceRequest.getUrl().toString();
            if (string != null) {
                sj3 sj3Var = sj3.a;
                if (!sj3Var.u(string) && !sj3Var.m(string)) {
                    return true;
                }
            }
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            sj3 sj3Var = sj3.a;
            if (sj3Var.u(str) || sj3Var.m(str)) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            return true;
        }
    }
}
