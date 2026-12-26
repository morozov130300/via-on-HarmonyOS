package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ux {
    public String a;
    public String b;

    public ux(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static ux a(JSONObject jSONObject) {
        ux uxVar = new ux();
        uxVar.e(u70.f(jSONObject, "name"));
        uxVar.d(u70.f(jSONObject, "arguments"));
        return uxVar;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public void d(String str) {
        this.b = str;
    }

    public void e(String str) {
        this.a = str;
    }

    public JSONObject f() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", this.a);
        jSONObject.put("arguments", this.b);
        return jSONObject;
    }

    public String toString() {
        return "ChatMessageToolCallFunction{name='" + this.a + "', arguments='" + this.b + "'}";
    }

    public ux() {
    }
}
