package defpackage;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class mb3 {
    public final tl2 a;
    public final jb3 b;
    public final a c;
    public final WeakReference d;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(String str, String str2);

        void b(String str, String str2);

        void c(String str, boolean z, int i);
    }

    public mb3(WebView webView, jb3 jb3Var, a aVar) {
        this.b = jb3Var;
        this.a = jb3Var.b();
        this.c = aVar;
        this.d = new WeakReference(webView);
    }

    public static /* synthetic */ void a(mb3 mb3Var, String str, String str2) {
        WebView webView = (WebView) mb3Var.d.get();
        if (webView == null) {
            return;
        }
        webView.evaluateJavascript("if(" + ("window.__viaDocument && window.__viaDocument.id===" + JSONObject.quote(str)) + "){\n" + str2 + "\n}", null);
    }

    public final void b(String str, String str2, String str3) {
        if (k(str) || j(str2, 1048584)) {
            return;
        }
        this.a.a(str2, str3);
    }

    public final void c(String str, String str2, String str3, String str4) {
        if (k(str) || j(str2, 2048)) {
            return;
        }
        this.c.b(str3, str4);
    }

    @JavascriptInterface
    public String call(String str, String str2) {
        if (k(str2)) {
            return null;
        }
        return g((WebView) this.d.get(), str);
    }

    public final String d(String str, String str2, String str3) {
        if (k(str) || j(str2, 32)) {
            return null;
        }
        String strF = this.a.F(str2, str3);
        return strF == null ? "undefined" : strF;
    }

    public final String e(String str, String str2, String str3) {
        if (k(str) || j(str2, 67108880)) {
            return null;
        }
        String strE = this.a.E(str2, str3);
        return strE == null ? "undefined" : strE;
    }

    public final String f(String str, String str2, String str3, String str4) {
        if (k(str) || j(str2, 2097154)) {
            return "undefined";
        }
        String value = this.a.getValue(str2, str3);
        return value == null ? str4 : value;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String g(WebView webView, String str) {
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("secret");
                if (k(strOptString)) {
                    return null;
                }
                String strOptString2 = jSONObject.optString("name");
                String strOptString3 = jSONObject.optString("identifier");
                if (strOptString2 != null && !strOptString2.isEmpty() && strOptString3 != null && !strOptString3.isEmpty()) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("arguments");
                    switch (strOptString2.hashCode()) {
                        case -1446301452:
                            if (strOptString2.equals("openOptions") && jSONObjectOptJSONObject != null) {
                                o(strOptString, jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.optString("namespace"));
                            }
                            break;
                        case -1130697082:
                            if (strOptString2.equals("deleteValue") && jSONObjectOptJSONObject != null) {
                                b(strOptString, strOptString3, jSONObjectOptJSONObject.optString("name"));
                            }
                            break;
                        case -61010092:
                            if (strOptString2.equals("setClipboard") && jSONObjectOptJSONObject != null) {
                                p(strOptString, strOptString3, jSONObjectOptJSONObject.optString("data"), jSONObjectOptJSONObject.optString("type"));
                            }
                            break;
                        case 107332:
                            if (strOptString2.equals("log") && jSONObjectOptJSONObject != null) {
                                m(strOptString, strOptString3, jSONObjectOptJSONObject.optString("message"));
                            }
                            break;
                        case 3237038:
                            if (strOptString2.equals("info")) {
                                return h(strOptString, strOptString3);
                            }
                            break;
                        case 433179488:
                            if (strOptString2.equals("listValues")) {
                                return l(strOptString, strOptString3);
                            }
                            break;
                        case 552559728:
                            if (strOptString2.equals("xmlhttpRequest") && jSONObjectOptJSONObject != null) {
                                return r(webView, strOptString, strOptString3, jSONObjectOptJSONObject.optString("details"), jSONObject.optString("document"));
                            }
                            break;
                        case 594258251:
                            if (strOptString2.equals("getResourceURL") && jSONObjectOptJSONObject != null) {
                                return e(strOptString, strOptString3, jSONObjectOptJSONObject.optString("resource"));
                            }
                            break;
                        case 1207466352:
                            if (strOptString2.equals("isInstalled") && jSONObjectOptJSONObject != null) {
                                return i(strOptString, jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.optString("namespace"));
                            }
                            break;
                        case 1242126545:
                            if (strOptString2.equals("getResourceText") && jSONObjectOptJSONObject != null) {
                                return d(strOptString, strOptString3, jSONObjectOptJSONObject.optString("resource"));
                            }
                            break;
                        case 1406685743:
                            if (strOptString2.equals("setValue") && jSONObjectOptJSONObject != null) {
                                q(strOptString, strOptString3, jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.optString("value", "undefined"));
                            }
                            break;
                        case 1427818632:
                            if (strOptString2.equals("download") && jSONObjectOptJSONObject != null) {
                                c(strOptString, strOptString3, jSONObjectOptJSONObject.optString("url"), jSONObjectOptJSONObject.optString("name"));
                            }
                            break;
                        case 1525822470:
                            if (strOptString2.equals("openInTab") && jSONObjectOptJSONObject != null) {
                                n(strOptString, strOptString3, jSONObjectOptJSONObject.optString("url"), jSONObjectOptJSONObject.optString("options"));
                            }
                            break;
                        case 1967798203:
                            if (strOptString2.equals("getValue") && jSONObjectOptJSONObject != null) {
                                return f(strOptString, strOptString3, jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.optString("value", "undefined"));
                            }
                            break;
                    }
                }
                return null;
            } catch (Exception e) {
                he3.i("Invalid userscript JSON (%s)", e.getClass().getSimpleName());
            }
        }
        return null;
    }

    public final String h(String str, String str2) {
        if (k(str) || str2 == null || str2.isEmpty()) {
            return null;
        }
        tq2 tq2VarR = this.a.r(str2);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scriptHandler", "Via");
            jSONObject.put("version", "2.0.0");
            jSONObject.put("scriptWillUpdate", false);
            JSONObject jSONObject2 = new JSONObject();
            if (tq2VarR != null) {
                jSONObject2.put("version", tq2VarR.i());
                jSONObject2.put("downloadURL", tq2VarR.b());
                jSONObject2.put("homepage", tq2VarR.c());
                jSONObject2.put("lastModified", tq2VarR.f());
                jSONObject2.put("name", tq2VarR.g());
                jSONObject2.put("supportURL", tq2VarR.h());
            }
            jSONObject.put("script", jSONObject2);
            return jSONObject.toString();
        } catch (Exception e) {
            he3.i("Invalid userscript JSON (%s)", e.getClass().getSimpleName());
            return "{}";
        }
    }

    public final String i(String str, String str2, String str3) {
        if (!k(str) && str2 != null && str3 != null) {
            he3.a("is installed, name: " + str2 + ", namespace: " + str3, new Object[0]);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", str2);
                tq2 tq2VarR = this.a.r(eb1.a(str3.concat(str2)));
                jSONObject.put("installed", tq2VarR != null);
                if (tq2VarR != null) {
                    jSONObject.put("enabled", tq2VarR.j());
                    jSONObject.put("version", tq2VarR.i());
                }
                return jSONObject.toString();
            } catch (Exception e) {
                he3.i("Invalid userscript JSON (%s)", e.getClass().getSimpleName());
            }
        }
        return null;
    }

    public final boolean j(String str, int i) {
        return !this.a.z(str, i);
    }

    public final boolean k(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        return !str.equals(this.b.n());
    }

    public final String l(String str, String str2) {
        if (k(str) || j(str2, 4194308)) {
            return null;
        }
        String[] strArrH = this.a.h(str2);
        if (strArrH == null || strArrH.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str3 : strArrH) {
            sb.append(",");
            sb.append(str3);
        }
        sb.deleteCharAt(0);
        return sb.toString();
    }

    public final void m(String str, String str2, String str3) {
        if (k(str) || j(str2, 512)) {
            return;
        }
        he3.a(str2 + ": " + str3, new Object[0]);
    }

    public final void n(String str, String str2, String str3, String str4) {
        boolean zOptBoolean;
        if (k(str) || j(str2, 268468224)) {
            return;
        }
        int iOptInt = -1;
        try {
            JSONObject jSONObject = new JSONObject(str4);
            zOptBoolean = jSONObject.optBoolean("active", false);
            try {
                iOptInt = jSONObject.optInt("insert", -1);
            } catch (JSONException e) {
                e = e;
                he3.i("Invalid userscript JSON (%s)", e.getClass().getSimpleName());
            }
        } catch (JSONException e2) {
            e = e2;
            zOptBoolean = false;
        }
        this.c.c(str3, zOptBoolean, iOptInt);
    }

    public final void o(String str, String str2, String str3) {
        if (k(str)) {
            return;
        }
        he3.a("open options, name: " + str2 + ", namespace: " + str3, new Object[0]);
    }

    public final void p(String str, String str2, String str3, String str4) {
        if (k(str) || j(str2, 1073742848)) {
            return;
        }
        if (str4 == null || str4.isEmpty() || "undefined".equals(str4) || "null".equals(str4)) {
            str4 = "text/plain";
        }
        this.c.a(str3, str4);
    }

    public final void q(String str, String str2, String str3, String str4) {
        if (k(str) || j(str2, 8388609)) {
            return;
        }
        this.a.d(str2, str3, str4);
    }

    public final String r(WebView webView, String str, String str2, String str3, final String str4) {
        if (k(str) || str2 == null || str2.isEmpty() || j(str2, -2147483392) || webView == null || str4.isEmpty()) {
            return "";
        }
        new zp3(webView, str3, new jb3.a() { // from class: lb3
            @Override // jb3.a
            public final void a(String str5) {
                mb3.a(this.a, str4, str5);
            }
        }).d();
        return null;
    }
}
