package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class px {
    public String a;
    public String b;
    public String c;
    public List d;
    public String e;

    public px(String str, String str2) {
        this.a = str;
        this.c = str2;
    }

    public static px a(JSONObject jSONObject) {
        px pxVar = new px();
        pxVar.f(u70.f(jSONObject, "content"));
        pxVar.g(u70.f(jSONObject, "reasoning_content"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tool_calls");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(tx.a(jSONArrayOptJSONArray.getJSONObject(i)));
            }
            pxVar.j(arrayList);
        }
        pxVar.i(u70.f(jSONObject, "tool_call_id"));
        pxVar.h(u70.f(jSONObject, "role"));
        return pxVar;
    }

    public static px l(String str) {
        px pxVar = new px();
        pxVar.h("user");
        pxVar.f(str);
        return pxVar;
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.c;
    }

    public List e() {
        return this.d;
    }

    public void f(String str) {
        this.a = str;
    }

    public void g(String str) {
        this.b = str;
    }

    public void h(String str) {
        this.c = str;
    }

    public void i(String str) {
        this.e = str;
    }

    public void j(List list) {
        this.d = list;
    }

    public JSONObject k() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", this.a);
        jSONObject.put("role", this.c);
        List list = this.d;
        if (list != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                jSONArray.put(((tx) it.next()).i());
            }
            jSONObject.put("tool_calls", jSONArray);
        }
        String str = this.e;
        if (str != null) {
            jSONObject.put("tool_call_id", str);
        }
        return jSONObject;
    }

    public String toString() {
        return "ChatMessage{content='" + this.a + "', reasoningContent='" + this.b + "', role='" + this.c + "', toolCalls=" + this.d + ", toolCallId='" + this.e + "'}";
    }

    public px() {
        this(null, null);
    }
}
