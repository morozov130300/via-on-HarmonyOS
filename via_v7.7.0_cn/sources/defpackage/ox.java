package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ox {
    public String a;
    public int b;
    public String c;
    public List d;

    public static ox a(String str) {
        return b(new JSONObject(str));
    }

    public static ox b(JSONObject jSONObject) {
        ox oxVar = new ox();
        oxVar.f(u70.f(jSONObject, "id"));
        oxVar.e(jSONObject.optInt("created", 0));
        oxVar.g(u70.f(jSONObject, "model"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("choices");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(mx.a(jSONArrayOptJSONArray.getJSONObject(i)));
            }
            oxVar.d(arrayList);
        }
        return oxVar;
    }

    public List c() {
        return this.d;
    }

    public void d(List list) {
        this.d = list;
    }

    public void e(int i) {
        this.b = i;
    }

    public void f(String str) {
        this.a = str;
    }

    public void g(String str) {
        this.c = str;
    }

    public String toString() {
        return "ChatCompletionDelta{id='" + this.a + "', created=" + this.b + ", model='" + this.c + "', choices=" + this.d + '}';
    }
}
