package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class i22 {
    public final WebView a;
    public final boolean d;
    public ValueCallback g;
    public int h;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final Runnable c = new Runnable() { // from class: g22
        @Override // java.lang.Runnable
        public final void run() {
            this.c.f();
        }
    };
    public final String e = UUID.randomUUID().toString();
    public final Map f = new TreeMap();

    public i22(WebView webView, boolean z) {
        this.a = webView;
        this.d = z && !URLUtil.isFileUrl(webView.getUrl());
    }

    public static /* synthetic */ void a(final i22 i22Var, String str) {
        if (i22Var.g == null) {
            return;
        }
        lk0.f(i22Var.a, null, "text", "true".equals(str) ? "window" : null, new ValueCallback() { // from class: h22
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                i22.b(this.a, (String) obj);
            }
        }, "request", i22Var.e);
    }

    public static /* synthetic */ void b(i22 i22Var, String str) {
        i22Var.getClass();
        try {
            i22Var.h = Integer.parseInt(str);
            if (i22Var.f.size() == i22Var.h) {
                i22Var.f();
            }
        } catch (NumberFormatException unused) {
            i22Var.f();
        }
    }

    public static /* synthetic */ void c(i22 i22Var, String str) {
        i22Var.getClass();
        try {
            Map map = i22Var.f;
            if (str == null) {
                str = "[]";
            }
            map.put(0, new JSONArray(str));
        } catch (JSONException unused) {
        }
        i22Var.f();
    }

    public static void h(WebView webView, JSONObject jSONObject) {
        i22 i22Var = (i22) webView.getTag(ub2.n1);
        if (i22Var == null || !i22Var.e.equals(jSONObject.optString("request"))) {
            return;
        }
        i22Var.f.put(Integer.valueOf(jSONObject.optInt("index")), jSONObject.optJSONArray("text"));
        if (i22Var.f.size() == i22Var.h) {
            i22Var.f();
        }
    }

    public void e() {
        this.b.removeCallbacks(this.c);
        if (this.a.getTag(ub2.n1) == this) {
            this.a.setTag(ub2.n1, null);
        }
        this.g = null;
    }

    public final void f() {
        if (this.g == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (JSONArray jSONArray2 : this.f.values()) {
            if (jSONArray2 != null) {
                for (int i = 0; i < jSONArray2.length(); i++) {
                    Object objOpt = jSONArray2.opt(i);
                    if (objOpt instanceof String) {
                        jSONArray.put(objOpt);
                    }
                }
            }
        }
        ValueCallback valueCallback = this.g;
        e();
        valueCallback.onReceiveValue(jSONArray.toString());
    }

    public void g(ValueCallback valueCallback) {
        this.g = valueCallback;
        this.b.postDelayed(this.c, 2000L);
        boolean z = this.d;
        WebView webView = this.a;
        if (z) {
            webView.setTag(ub2.n1, this);
            this.a.evaluateJavascript("!!document.querySelector('.via-reader-body')", new ValueCallback() { // from class: e22
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    i22.a(this.a, (String) obj);
                }
            });
        } else {
            webView.evaluateJavascript("(function(){var text=" + je2.a.k(true) + "return JSON.parse(text);})();", new ValueCallback() { // from class: f22
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    i22.c(this.a, (String) obj);
                }
            });
        }
    }
}
