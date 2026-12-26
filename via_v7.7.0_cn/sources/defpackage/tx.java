package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class tx {
    public String a;
    public ux b;
    public String c;
    public int d;

    public static tx a(JSONObject jSONObject) {
        tx txVar = new tx();
        txVar.f(u70.f(jSONObject, "id"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("function");
        if (jSONObjectOptJSONObject != null) {
            txVar.e(ux.a(jSONObjectOptJSONObject));
        }
        txVar.h(u70.f(jSONObject, "type"));
        txVar.g(jSONObject.optInt("index", 0));
        return txVar;
    }

    public ux b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public int d() {
        return this.d;
    }

    public void e(ux uxVar) {
        this.b = uxVar;
    }

    public void f(String str) {
        this.a = str;
    }

    public void g(int i) {
        this.d = i;
    }

    public void h(String str) {
        this.c = str;
    }

    public JSONObject i() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", this.a);
        ux uxVar = this.b;
        if (uxVar != null) {
            jSONObject.put("function", uxVar.f());
        }
        jSONObject.put("type", this.c);
        return jSONObject;
    }

    public String toString() {
        return "ChatMessageToolCall{id='" + this.a + "', function=" + this.b + ", type='" + this.c + "', index=" + this.d + '}';
    }
}
