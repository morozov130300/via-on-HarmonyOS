package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class lx {
    public int a;
    public px b;
    public String c;

    public static lx a(JSONObject jSONObject) {
        lx lxVar = new lx();
        lxVar.e(jSONObject.optInt("index", 0));
        lxVar.d(u70.f(jSONObject, "finish_reason"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("message");
        if (jSONObjectOptJSONObject != null) {
            lxVar.f(px.a(jSONObjectOptJSONObject));
        }
        return lxVar;
    }

    public String b() {
        return this.c;
    }

    public px c() {
        return this.b;
    }

    public void d(String str) {
        this.c = str;
    }

    public void e(int i) {
        this.a = i;
    }

    public void f(px pxVar) {
        this.b = pxVar;
    }

    public String toString() {
        return "ChatChoice{index=" + this.a + ", message=" + this.b + ", finishReason='" + this.c + "'}";
    }
}
