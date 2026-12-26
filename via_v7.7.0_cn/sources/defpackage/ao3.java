package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ao3 implements p83 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final String f;

    public ao3(String str, String str2, String str3, boolean z, boolean z2, String str4, boolean z3) {
        if (str == null || str.isEmpty()) {
            this.a = null;
        } else {
            this.a = (z3 && str.endsWith("/")) ? str : mo3.a.c(str);
        }
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = z2;
        this.f = str4;
    }

    public static ao3 b(JSONObject jSONObject, String str, String str2) {
        String strOptString = jSONObject.optString("url");
        String strOptString2 = jSONObject.optString("user");
        String strOptString3 = jSONObject.optString("pass");
        String strOptString4 = jSONObject.optString("path");
        boolean zOptBoolean = jSONObject.optBoolean("digestAuth", false);
        if (!strOptString2.isEmpty()) {
            strOptString2 = dw0.a(str, str2, strOptString2);
        }
        String str3 = strOptString2;
        if (!strOptString3.isEmpty()) {
            strOptString3 = dw0.a(str, str2, strOptString3);
        }
        return new ao3(strOptString, str3, strOptString3, zOptBoolean, jSONObject.optBoolean("trustSelfSigned", false), strOptString4, true);
    }

    @Override // defpackage.p83
    public boolean a() {
        String str;
        String str2;
        String str3 = this.a;
        return str3 == null || str3.isEmpty() || (str = this.b) == null || str.isEmpty() || (str2 = this.c) == null || str2.isEmpty();
    }

    public String c() {
        String str = this.a;
        if (str == null) {
            return null;
        }
        return mo3.a.c(str);
    }

    public String d() {
        return this.c;
    }

    public String e() {
        return this.f;
    }

    public String f() {
        return this.b;
    }

    public boolean g() {
        return this.d;
    }

    public boolean h() {
        return this.e;
    }

    public boolean i(ao3 ao3Var) {
        return mo3.a.j(c(), this.b, k(), ao3Var.c(), ao3Var.b, ao3Var.k());
    }

    public String j() {
        return this.a;
    }

    public String k() {
        String str = this.f;
        return (str == null || str.isEmpty()) ? mo3.a.h(null) : this.f;
    }

    public JSONObject l(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str3 = this.a;
        if (str3 != null && !str3.isEmpty()) {
            jSONObject.put("url", this.a);
        }
        String str4 = this.b;
        if (str4 != null && !str4.isEmpty()) {
            jSONObject.put("user", dw0.f(str, str2, this.b));
        }
        String str5 = this.c;
        if (str5 != null && !str5.isEmpty()) {
            jSONObject.put("pass", dw0.f(str, str2, this.c));
        }
        jSONObject.put("digestAuth", this.d);
        jSONObject.put("trustSelfSigned", this.e);
        jSONObject.put("path", this.f);
        return jSONObject;
    }

    public ao3 m(ao3 ao3Var) {
        return new ao3(this.a, this.b, ao3Var.c, ao3Var.d, ao3Var.e, ao3Var.f, true);
    }

    public ao3(String str, String str2, String str3, boolean z, String str4) {
        this(str, str2, str3, z, false, str4);
    }

    public ao3(String str, String str2, String str3, boolean z, boolean z2, String str4) {
        this(str, str2, str3, z, z2, str4, false);
    }

    public ao3() {
        this(null, null, null, false, null);
    }
}
