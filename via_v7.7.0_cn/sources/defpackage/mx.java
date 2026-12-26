package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class mx {
    public int a;
    public px b;
    public String c;

    public static mx a(JSONObject jSONObject) {
        mx mxVar = new mx();
        mxVar.f(jSONObject.optInt("index", 0));
        mxVar.e(u70.f(jSONObject, "finish_reason"));
        mxVar.d(px.a(jSONObject.getJSONObject("delta")));
        return mxVar;
    }

    public px b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public void d(px pxVar) {
        this.b = pxVar;
    }

    public void e(String str) {
        this.c = str;
    }

    public void f(int i) {
        this.a = i;
    }

    public String toString() {
        return "ChatChoiceDelta{index=" + this.a + ", delta=" + this.b + ", finishReason='" + this.c + "'}";
    }
}
