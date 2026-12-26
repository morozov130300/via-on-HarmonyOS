package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class v2 {
    public int a;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public int b = 0;
    public int h = 0;
    public String[] i = new String[0];

    public static v2 l(JSONObject jSONObject) {
        v2 v2Var = new v2();
        if (jSONObject != null && !jSONObject.isNull("url") && !jSONObject.isNull("code")) {
            v2Var.u(jSONObject.optString("url"));
            v2Var.n(jSONObject.optString("code"));
            if (!jSONObject.isNull("oid")) {
                v2Var.s(jSONObject.optInt("oid"));
            }
            if (!jSONObject.isNull("name")) {
                v2Var.r(jSONObject.optString("name"));
            }
            if (!jSONObject.isNull("author")) {
                v2Var.m(jSONObject.optString("author"));
            }
            if (!jSONObject.isNull("info")) {
                v2Var.q(jSONObject.optString("info"));
            }
            if (!jSONObject.isNull("flag")) {
                v2Var.o(jSONObject.optInt("flag", 0));
            }
        }
        return v2Var;
    }

    public String a() {
        return this.d;
    }

    public String b() {
        return this.g;
    }

    public int c() {
        return this.a;
    }

    public String d() {
        return this.f;
    }

    public String e() {
        return this.c;
    }

    public int f() {
        return this.b;
    }

    public String[] g() {
        return this.i;
    }

    public String h() {
        return this.e;
    }

    public boolean i() {
        return (this.h & 1) == 1;
    }

    public boolean j() {
        return !k();
    }

    public boolean k() {
        String str;
        String str2 = this.e;
        return str2 == null || str2.isEmpty() || (str = this.g) == null || str.isEmpty();
    }

    public void m(String str) {
        this.d = str;
    }

    public void n(String str) {
        this.g = str;
    }

    public void o(int i) {
        this.h = i;
    }

    public void p(int i) {
        this.a = i;
    }

    public void q(String str) {
        this.f = str;
    }

    public void r(String str) {
        this.c = str;
    }

    public void s(int i) {
        this.b = i;
    }

    public final void t(String[] strArr) {
        this.i = strArr;
    }

    public String toString() {
        return "AddonItem{id=" + this.a + ", oid=" + this.b + ", name='" + this.c + "', author='" + this.d + "', url='" + this.e + "', info='" + this.f + "', code='" + this.g + "', flag=" + this.h + '}';
    }

    public void u(String str) {
        this.e = str;
        t((str == null || str.isEmpty()) ? new String[0] : (String[]) f53.o(str, ',').toArray(new String[0]));
    }
}
