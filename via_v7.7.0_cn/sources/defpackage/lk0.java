package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.tuyafeng.wormhole.AdMarkingBridge;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class lk0 {
    public volatile String c;
    public volatile co2 g;
    public volatile d22.a h;
    public volatile String i;
    public final String a = UUID.randomUUID().toString();
    public final String b = UUID.randomUUID().toString();
    public final Map d = new ConcurrentHashMap();
    public final SparseArray e = new SparseArray();
    public final Handler f = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public final String a;
        public final String b;
        public final String c;
        public final Set d = new HashSet();
        public final boolean e;

        public a(String str, JSONObject jSONObject, boolean z) {
            this.a = str;
            this.e = z;
            this.b = jSONObject.toString();
            this.c = jSONObject.optString("origin");
        }
    }

    public static /* synthetic */ void a(lk0 lk0Var, String str, Runnable runnable) {
        if (str.equals(lk0Var.i)) {
            runnable.run();
        }
    }

    public static void d(StringBuilder sb, String str) {
        sb.append("try{");
        sb.append(str);
        sb.append("\n}catch(e){}");
    }

    public static void e(WebView webView) {
        lk0 lk0Var = (lk0) webView.getTag(ub2.o1);
        if (lk0Var == null) {
            return;
        }
        lk0Var.t(null);
        if (lk0Var.g != null) {
            lk0Var.g.remove();
            lk0Var.g = null;
        }
        webView.setTag(ub2.o1, null);
    }

    public static void f(WebView webView, String str, String str2, String str3, ValueCallback valueCallback, Object... objArr) {
        final lk0 lk0VarI = i(webView);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("op", str2);
            boolean z = false;
            for (int i = 0; i < objArr.length; i += 2) {
                jSONObject.put((String) objArr[i], objArr[i + 1]);
            }
            final String str4 = "via:command:" + UUID.randomUUID();
            Map map = lk0VarI.d;
            if (str3 == null && str == null) {
                z = true;
            }
            map.put(str4, new a(str, jSONObject, z));
            webView.postDelayed(new Runnable() { // from class: ik0
                @Override // java.lang.Runnable
                public final void run() {
                    this.c.d.remove(str4);
                }
            }, 3000L);
            String str5 = str == null ? "" : ",viaTarget:" + JSONObject.quote(str);
            String str6 = str3 == null ? "for(var i=0;i<w.length;i++)visit(w[i]);" : "";
            StringBuilder sb = new StringBuilder("(function(){var n=0;function visit(w){try{w.postMessage({viaCommand:'");
            sb.append(str4);
            sb.append("'");
            sb.append(str5);
            sb.append(",index:n++},'*');");
            sb.append(str6);
            sb.append("}catch(e){}}visit(");
            if (str3 == null) {
                str3 = "window";
            }
            sb.append(str3);
            sb.append(");return n})()");
            webView.evaluateJavascript(sb.toString(), valueCallback);
        } catch (JSONException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static lk0 i(WebView webView) {
        lk0 lk0Var = (lk0) webView.getTag(ub2.o1);
        if (lk0Var != null) {
            return lk0Var;
        }
        lk0 lk0Var2 = new lk0();
        webView.setTag(ub2.o1, lk0Var2);
        return lk0Var2;
    }

    public static void l(WebView webView, String str, d22.a aVar) {
        StringBuilder sb = new StringBuilder();
        d(sb, gy.a(aVar.a, Integer.toString(aVar.i)));
        if (aVar.j) {
            d(sb, ug1.a.b());
        }
        d(sb, a00.b(aVar.a, str));
        d(sb, jd.a.c(str, false));
        kt1.a.a(new n4(webView), str, String.valueOf(webView.getId()), aVar.g, sb.toString());
    }

    public static boolean m(WebView webView) {
        lk0 lk0Var = (lk0) webView.getTag(ub2.o1);
        return (lk0Var == null || lk0Var.g == null) ? false : true;
    }

    public static void q(WebView webView, String str, String str2, Object... objArr) {
        f(webView, str, str2, null, null, objArr);
    }

    public static boolean u() {
        return np3.a("DOCUMENT_START_SCRIPT");
    }

    public void g(WebView webView, String str, JSONArray jSONArray) {
        String str2 = "if(window.__viaDocument && window.__viaDocument.id===" + JSONObject.quote(str) + "){\n";
        for (int i = 0; i < jSONArray.length(); i++) {
            webView.evaluateJavascript(str2 + jSONArray.optString(i) + "\n}", null);
        }
    }

    public synchronized void h(final WebView webView, String str, final String str2, int i, JSONArray jSONArray) {
        try {
            if (this.a.equals(str) && str2.equals(this.i)) {
                JSONArray jSONArray2 = (JSONArray) this.e.get(i);
                if (jSONArray2 == null) {
                    return;
                }
                this.e.remove(i);
                final JSONArray jSONArray3 = new JSONArray();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    int iOptInt = jSONArray.optInt(i2, -1);
                    if (iOptInt >= 0 && iOptInt < jSONArray2.length()) {
                        jSONArray3.put(jSONArray2.optString(iOptInt));
                    }
                }
                if (jSONArray3.length() > 0) {
                    o(str2, new Runnable() { // from class: jk0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.c.g(webView, str2, jSONArray3);
                        }
                    });
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String j(String str, Callable callable) {
        if (this.a.equals(str) && this.g != null) {
            try {
                return (String) callable.call();
            } catch (Exception e) {
                he3.k(e, "Document script lookup failed", new Object[0]);
            }
        }
        return "null";
    }

    public void k(WebView webView, String str) {
        if (this.g == null && u()) {
            Context context = webView.getContext();
            String strReplace = a00.c(context).replace("__X__", "command.x").replace("__Y__", "command.y").replace("__WW__", "command.width").replace("__WH__", "command.height").replace("__RADIUS__", "command.radius").replace("__BOUNDS__", "command.bounds").replace("__SECRET__", "secret").replace("__TOKEN__", "command.token").replace("__FROM__", "command.from");
            String strReplace2 = fk0.a(context).replace("__KEY__", this.a).replace("__SECRET__", str).replace("__RUN_AT_STAGES__", dl3.a.d("send(stage);")).replace("__CLIPBOARD__", gy.a(context, "settings & 3")).replace("__WEBRTC__", ug1.a.b());
            StringBuilder sb = new StringBuilder();
            sb.append(lm3.b(context, str));
            sb.append(a00.b(context, this.b));
            jd jdVar = jd.a;
            sb.append(jdVar.c(this.b, false));
            String strReplace3 = strReplace2.replace("__BUILTINS__", sb.toString());
            g4 g4Var = g4.a;
            this.g = mp3.a(webView, strReplace3.replace("__PASS_FOCUS__", g4Var.b()).replace("__PASS_FILL__", g4Var.a()).replace("__MARKER__", j2.a.e(str, AdMarkingBridge.FRAME)).replace("__SELECT__", strReplace).replace("__DOWNLOAD__", jdVar.a()), Collections.singleton("*"));
        }
    }

    public synchronized void n(String str, int i, JSONArray jSONArray) {
        if (str.equals(this.i)) {
            this.e.put(i, jSONArray);
        }
    }

    public void o(final String str, final Runnable runnable) {
        this.f.post(new Runnable() { // from class: kk0
            @Override // java.lang.Runnable
            public final void run() {
                lk0.a(this.c, str, runnable);
            }
        });
    }

    public void p(Runnable runnable) {
        this.f.postAtTime(runnable, this, SystemClock.uptimeMillis() + 50);
    }

    public int r() {
        d22.a aVar = this.h;
        if (aVar == null) {
            return 0;
        }
        return aVar.i | (aVar.j ? 4 : 0);
    }

    public synchronized String s(String str, String str2, boolean z) {
        try {
            if (this.a.equals(str) && this.h != null && this.g != null) {
                if (z) {
                    this.e.clear();
                    this.i = str2;
                    this.c = UUID.randomUUID().toString();
                }
                return this.c == null ? "null" : JSONObject.quote(this.c);
            }
            return "null";
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void t(d22.a aVar) {
        try {
            this.h = aVar;
            if (aVar == null) {
                this.f.removeCallbacksAndMessages(this);
                this.e.clear();
                this.i = null;
                this.c = null;
            }
            this.d.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public String v(String str, String str2, String str3, String str4) {
        a aVar;
        if (!this.a.equals(str) || str2 == null || str3 == null || (aVar = (a) this.d.get(str2)) == null) {
            return "null";
        }
        String str5 = aVar.a;
        if (str5 != null && !str5.equals(str3)) {
            return "false";
        }
        if (!aVar.c.isEmpty() && !aVar.c.equals(str4)) {
            return "false";
        }
        synchronized (aVar) {
            try {
                if (aVar.e || aVar.d.isEmpty()) {
                    return aVar.d.add(str3) ? aVar.b : "false";
                }
                return "false";
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void w(String str) {
        if (str.equals(this.i)) {
            this.e.clear();
            this.i = null;
            this.c = null;
        }
    }
}
