package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class rw2 {
    public int a;
    public String b;
    public String c;
    public String d;
    public int e;
    public int f;
    public long g;
    public long h;

    public rw2(int i, String str, String str2, int i2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.f = i2;
    }

    public static rw2 i(int i, String str) {
        return j(i, str, null);
    }

    public static rw2 j(int i, String str, String str2) {
        rw2 rw2Var = new rw2(i, str, str2, 2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        rw2Var.s(jCurrentTimeMillis);
        rw2Var.p(jCurrentTimeMillis);
        return rw2Var;
    }

    public static rw2 k(String str, String str2) {
        return j(0, str, str2);
    }

    public static rw2 l(int i, String str, String str2) {
        rw2 rw2Var = new rw2(i, str, str2, 1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        rw2Var.s(jCurrentTimeMillis);
        rw2Var.p(jCurrentTimeMillis);
        return rw2Var;
    }

    public static rw2 m(String str, String str2) {
        return l(0, str, str2);
    }

    public static rw2 n(JSONObject jSONObject) {
        rw2 rw2Var = null;
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                rw2 rw2Var2 = new rw2();
                try {
                    rw2Var2.r(jSONObject.optInt("id"));
                    rw2Var2.u(jSONObject.optString("title"));
                    rw2Var2.o(jSONObject.optString("content"));
                    rw2Var2.t(jSONObject.optString("note"));
                    rw2Var2.q(jSONObject.optInt("flag"));
                    rw2Var2.v(jSONObject.optInt("type"));
                    rw2Var2.s(jSONObject.optLong("lastUpdatedAt"));
                    rw2Var2.p(jSONObject.optLong("createdAt"));
                    return rw2Var2;
                } catch (Exception e) {
                    e = e;
                    rw2Var = rw2Var2;
                    e.printStackTrace();
                    return rw2Var;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        return rw2Var;
    }

    public String a() {
        return this.c;
    }

    public long b() {
        return this.h;
    }

    public int c() {
        return this.e;
    }

    public int d() {
        return this.a;
    }

    public long e() {
        return this.g;
    }

    public String f() {
        return this.d;
    }

    public String g() {
        return this.b;
    }

    public int h() {
        return this.f;
    }

    public void o(String str) {
        if (str != null && str.isEmpty()) {
            str = null;
        }
        this.c = str;
    }

    public void p(long j) {
        this.h = j;
    }

    public void q(int i) {
        this.e = i;
    }

    public void r(int i) {
        this.a = i;
    }

    public void s(long j) {
        this.g = j;
    }

    public void t(String str) {
        if (str != null && str.isEmpty()) {
            str = null;
        }
        this.d = str;
    }

    public String toString() {
        return "SettingsData{id=" + this.a + ", key='" + this.b + "', content='" + this.c + "', note='" + this.d + "', flag=" + this.e + ", type=" + this.f + ", lastUpdatedAt=" + this.g + ", createdAt=" + this.h + '}';
    }

    public void u(String str) {
        if (str != null && str.isEmpty()) {
            str = null;
        }
        this.b = str;
    }

    public void v(int i) {
        this.f = i;
    }

    public JSONObject w() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("id", Integer.valueOf(this.a));
            jSONObject.putOpt("title", this.b);
            jSONObject.putOpt("content", this.c);
            jSONObject.putOpt("note", this.d);
            jSONObject.putOpt("flag", Integer.valueOf(this.e));
            jSONObject.putOpt("type", Integer.valueOf(this.f));
            jSONObject.putOpt("lastUpdatedAt", Long.valueOf(this.g));
            jSONObject.putOpt("createdAt", Long.valueOf(this.h));
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public rw2() {
    }
}
