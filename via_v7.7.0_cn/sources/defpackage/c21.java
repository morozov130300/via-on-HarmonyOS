package defpackage;

import java.io.File;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class c21 {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public boolean f;
    public int g;

    public c21(c21 c21Var) {
        this.f = false;
        this.g = 0;
        this.b = c21Var.b;
        this.e = c21Var.e;
        this.f = c21Var.f;
        a(c21Var);
    }

    public static c21 b(JSONObject jSONObject) {
        c21 c21Var = new c21();
        try {
            if (jSONObject.isNull("url")) {
                return null;
            }
            String strTrim = jSONObject.optString("url", "").trim();
            if (strTrim.isEmpty()) {
                return null;
            }
            c21Var.p(strTrim);
            if (!jSONObject.isNull("filePath")) {
                c21Var.k(jSONObject.getString("filePath"));
                if (!jSONObject.isNull("enabled")) {
                    c21Var.j(jSONObject.getBoolean("enabled"));
                }
                if (!jSONObject.isNull("size")) {
                    c21Var.n(jSONObject.getInt("size"));
                }
            }
            if (!jSONObject.isNull("title")) {
                c21Var.o(jSONObject.getString("title"));
            }
            if (!jSONObject.isNull("homepage")) {
                c21Var.l(jSONObject.getString("homepage"));
            }
            if (!jSONObject.isNull("license")) {
                c21Var.m(jSONObject.getString("license"));
            }
            return c21Var;
        } catch (Exception e) {
            e.printStackTrace();
            return c21Var;
        }
    }

    public static c21 i(String str) {
        try {
            return b(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public void a(c21 c21Var) {
        this.a = c21Var.a;
        this.c = c21Var.c;
        this.d = c21Var.d;
        this.g = c21Var.g;
    }

    public String c() {
        return this.e;
    }

    public long d() {
        String str = this.e;
        if (str != null && !str.isEmpty()) {
            File file = new File(this.e);
            if (file.exists()) {
                return file.lastModified();
            }
        }
        return 0L;
    }

    public int e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            String str = this.b;
            String str2 = ((c21) obj).b;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return this.a;
    }

    public String g() {
        return this.b;
    }

    public boolean h() {
        return this.f;
    }

    public int hashCode() {
        String str = this.b;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public void j(boolean z) {
        this.f = z;
    }

    public void k(String str) {
        this.e = str;
    }

    public void l(String str) {
        this.c = str;
    }

    public void m(String str) {
        this.d = str;
    }

    public void n(int i) {
        this.g = i;
    }

    public void o(String str) {
        this.a = str;
    }

    public void p(String str) {
        this.b = str;
    }

    public String q() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("title", this.a);
            jSONObject.put("url", this.b);
            jSONObject.put("homepage", this.c);
            jSONObject.put("license", this.d);
            jSONObject.put("filePath", this.e);
            String str = this.e;
            if (str != null && !str.isEmpty()) {
                jSONObject.put("enabled", this.f);
                jSONObject.put("size", this.g);
            }
            return jSONObject.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String toString() {
        return "FilterSubscription{title='" + this.a + "', url='" + this.b + "', homepage='" + this.c + "', license='" + this.d + "', filePath='" + this.e + "', enabled=" + this.f + ", size=" + this.g + '}';
    }

    public c21() {
        this.f = false;
        this.g = 0;
    }

    public c21(String str, String str2, String str3, boolean z) {
        this.g = 0;
        this.b = str;
        this.e = str2;
        this.a = str3;
        this.f = z;
    }
}
