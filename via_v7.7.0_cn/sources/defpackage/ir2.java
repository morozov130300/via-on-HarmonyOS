package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ir2 {
    public int a;
    public String b;
    public String c;
    public String d;
    public String e;

    public static ir2 a(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                ir2 ir2Var = new ir2();
                ir2Var.k(jSONObject.optInt("runAt", 0));
                ir2Var.j(jSONObject.optString("matches"));
                ir2Var.g(jSONObject.optString("excludeMatches"));
                ir2Var.i(jSONObject.optString("includes"));
                ir2Var.h(jSONObject.optString("excludes"));
                return ir2Var;
            } catch (Exception e) {
                he3.i("Invalid userscript JSON (%s)", e.getClass().getSimpleName());
            }
        }
        return null;
    }

    public static String l(ir2 ir2Var) {
        if (ir2Var != null && (ir2Var.a != 0 || ir2Var.b != null || ir2Var.c != null || ir2Var.d != null || ir2Var.e != null)) {
            try {
                JSONObject jSONObject = new JSONObject();
                if (ir2Var.f() != 0) {
                    jSONObject.put("runAt", ir2Var.f());
                }
                jSONObject.put("matches", ir2Var.e());
                jSONObject.put("excludeMatches", ir2Var.b());
                jSONObject.put("includes", ir2Var.d());
                jSONObject.put("excludes", ir2Var.c());
                return jSONObject.toString();
            } catch (JSONException e) {
                he3.i("Invalid userscript JSON (%s)", e.getClass().getSimpleName());
            }
        }
        return null;
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.e;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.b;
    }

    public int f() {
        return this.a;
    }

    public void g(String str) {
        this.c = str;
    }

    public void h(String str) {
        this.e = str;
    }

    public void i(String str) {
        this.d = str;
    }

    public void j(String str) {
        this.b = str;
    }

    public void k(int i) {
        this.a = i;
    }
}
