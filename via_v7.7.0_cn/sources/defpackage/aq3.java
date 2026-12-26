package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class aq3 {
    public String a;
    public int b = 0;
    public String c;
    public String d;
    public String e;
    public String f;
    public List g;
    public int h;
    public String i;
    public JSONObject j;
    public boolean k;
    public long l;
    public long m;
    public boolean n;
    public boolean o;

    public aq3(JSONObject jSONObject) {
        this.j = jSONObject;
    }

    public final int a() {
        Iterator it = this.g.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((String) it.next()).length();
        }
        return length;
    }

    public String b(String[] strArr) {
        String str;
        String string = (this.g == null || !c()) ? null : UUID.randomUUID().toString();
        if (string == null) {
            str = null;
        } else {
            str = this.f + string;
        }
        JSONObject jSONObjectQ = q(str);
        String strL = dl3.a.l(strArr, jSONObjectQ != null ? JSONObject.quote(jSONObjectQ.toString()) : null);
        if (string == null || strL == null || jSONObjectQ == null) {
            return strL;
        }
        int iIndexOf = strL.indexOf(string);
        StringBuilder sb = new StringBuilder((strL.length() - string.length()) + a());
        sb.append((CharSequence) strL, 0, iIndexOf);
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
        }
        sb.append((CharSequence) strL, iIndexOf + string.length(), strL.length());
        return sb.toString();
    }

    public boolean c() {
        if (this.n || this.o) {
            return false;
        }
        return (this.g == null && this.e == null) ? false : true;
    }

    public void d(String str) {
        this.a = str;
    }

    public void e(boolean z) {
        this.k = z;
    }

    public void f(int i) {
        this.l = i;
    }

    public void g(boolean z) {
        this.n = z;
    }

    public void h(boolean z) {
        this.o = z;
    }

    public void i(int i) {
        this.b = i;
    }

    public void j(String str, List list) {
        if (str == null) {
            str = "text/plain";
        }
        int iIndexOf = str.indexOf(59);
        StringBuilder sb = new StringBuilder("data:");
        if (iIndexOf > 0) {
            str = str.substring(0, iIndexOf);
        }
        sb.append(str);
        sb.append(";base64,");
        this.f = sb.toString();
        this.g = list;
    }

    public void k(String str) {
        this.c = str;
    }

    public void l(String str) {
        this.e = str;
    }

    public void m(String str) {
        this.d = str;
    }

    public void n(int i) {
        this.h = i;
    }

    public void o(String str) {
        this.i = str;
    }

    public void p(long j) {
        this.m = j;
    }

    public final JSONObject q(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.o) {
                jSONObject.put("finalUrl", this.a);
                jSONObject.put("readyState", this.b);
                jSONObject.put("status", this.h);
                jSONObject.put("statusText", this.i);
                jSONObject.put("responseHeaders", this.c);
            }
            if (!this.n && !this.o) {
                String str2 = this.d;
                if (str2 != null) {
                    jSONObject.put("responseType", str2.isEmpty() ? "undefined" : this.d);
                }
                if (str != null) {
                    jSONObject.put("responseDataUrl", str);
                }
                String str3 = this.e;
                if (str3 != null) {
                    jSONObject.put("responseText", str3);
                }
                JSONObject jSONObject2 = this.j;
                if (jSONObject2 != null) {
                    jSONObject.put("context", jSONObject2);
                }
                return jSONObject;
            }
            jSONObject.put("lengthComputable", this.k);
            jSONObject.put("loaded", this.l);
            jSONObject.put("total", this.m);
            return jSONObject;
        } catch (JSONException unused) {
            he3.a("Could not serialize GM XHR response", new Object[0]);
            return null;
        }
    }
}
