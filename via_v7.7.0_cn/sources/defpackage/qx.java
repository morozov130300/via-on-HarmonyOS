package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class qx {
    public String a;
    public List b;
    public boolean c;
    public double d;
    public List e;

    public qx(String str, List list, boolean z, double d, List list2) {
        this.a = str;
        this.b = list;
        this.c = z;
        this.d = d;
        this.e = list2;
    }

    public String a() {
        return b().toString();
    }

    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("model", this.a);
        jSONObject.put("stream", this.c);
        jSONObject.put("temperature", this.d);
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            jSONArray.put(((px) it.next()).k());
        }
        jSONObject.put("messages", jSONArray);
        List list = this.e;
        if (list == null || list.isEmpty()) {
            return jSONObject;
        }
        JSONArray jSONArray2 = new JSONArray();
        Iterator it2 = this.e.iterator();
        if (it2.hasNext()) {
            su1.a(it2.next());
            throw null;
        }
        jSONObject.put("tools", jSONArray2);
        return jSONObject;
    }

    public String toString() {
        return "ChatRequest{model='" + this.a + "', messages=" + this.b + ", stream=" + this.c + ", temperature=" + this.d + '}';
    }
}
