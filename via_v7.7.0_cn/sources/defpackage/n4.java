package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class n4 implements wp3 {
    public final WeakReference a;

    public n4(WebView webView) {
        webView.getClass();
        this.a = new WeakReference(webView);
    }

    public static void b(m71 m71Var, String str) {
        if (str != null && str.length() > 2 && str.charAt(0) == '\"') {
            str = w53.M0(s53.C(s53.C(str.substring(1, str.length() - 1), "\\\"", "\"", false, 4, null), "\\\\", "\\", false, 4, null)).toString();
        }
        m71Var.invoke(str, null);
    }

    @Override // defpackage.wp3
    public void a(String str, final m71 m71Var) {
        WebView webView = (WebView) this.a.get();
        if (webView == null) {
            if (m71Var != null) {
                m71Var.invoke(null, "WebView reference is null");
            }
        } else if (str == null || str.length() == 0) {
            if (m71Var != null) {
                m71Var.invoke(null, "Script is empty");
            }
        } else if (m71Var == null) {
            webView.evaluateJavascript(str, null);
        } else {
            webView.evaluateJavascript(str, new ValueCallback() { // from class: m4
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    n4.b(m71Var, (String) obj);
                }
            });
        }
    }

    @Override // defpackage.wp3
    public String getUrl() {
        WebView webView = (WebView) this.a.get();
        if (webView != null) {
            return webView.getUrl();
        }
        return null;
    }

    @Override // defpackage.wp3
    public boolean isJavaScriptEnabled() {
        WebSettings settings;
        WebView webView = (WebView) this.a.get();
        if (webView == null || (settings = webView.getSettings()) == null) {
            return true;
        }
        return settings.getJavaScriptEnabled();
    }
}
