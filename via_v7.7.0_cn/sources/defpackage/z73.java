package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class z73 {
    public final String a;
    public final int b;
    public int c;
    public p83 d;

    public z73(z73 z73Var) {
        this(z73Var.d(), z73Var.f(), z73Var.c(), z73Var.e());
    }

    public static z73 a(JSONObject jSONObject, String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null && jSONObject.length() != 0) {
            String strOptString = jSONObject.optString("id");
            int iOptInt = jSONObject.optInt("type");
            if (!strOptString.isEmpty() && iOptInt == 1 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("config")) != null && jSONObjectOptJSONObject.length() != 0) {
                return new z73(strOptString, iOptInt, jSONObject.optInt("flags"), ao3.b(jSONObjectOptJSONObject, str, str2));
            }
        }
        return null;
    }

    public int b() {
        return this.c & 112;
    }

    public int c() {
        return this.c;
    }

    public String d() {
        return this.a;
    }

    public p83 e() {
        return this.d;
    }

    public int f() {
        return this.b;
    }

    public boolean g() {
        return (this.c & 1) == 1;
    }

    public void h(boolean z) {
        int i = this.c;
        if (z) {
            this.c = i | 1;
        } else {
            this.c = i & (-2);
        }
    }

    public void i(int i) {
        this.c = (i & 112) | (this.c & (-113));
    }

    public JSONObject j(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.a);
            jSONObject.put("flags", this.c);
            jSONObject.put("type", this.b);
            if (this.b == 1) {
                p83 p83Var = this.d;
                if (p83Var instanceof ao3) {
                    jSONObject.put("config", ((ao3) p83Var).l(str, str2));
                    return jSONObject;
                }
            }
            return jSONObject;
        } catch (JSONException e) {
            he3.b(e);
            return jSONObject;
        }
    }

    public String toString() {
        return "SyncingConfig{id='" + this.a + "', type=" + this.b + ", flags=" + this.c + ", storageConfig=" + this.d + '}';
    }

    public z73(String str, int i, int i2, p83 p83Var) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = p83Var;
    }
}
