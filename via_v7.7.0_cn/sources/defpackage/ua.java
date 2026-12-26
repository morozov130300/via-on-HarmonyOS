package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ua {
    public static final String a(Map map) {
        map.getClass();
        String string = c(map).toString();
        string.getClass();
        return string;
    }

    public static final Map b(JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        fv2 fv2VarD = lv2.d(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : fv2VarD) {
            Object obj2 = jSONObject.get((String) obj);
            obj2.getClass();
            linkedHashMap.put(obj, d(obj2));
        }
        return linkedHashMap;
    }

    public static final JSONObject c(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            key.getClass();
            jSONObject.put((String) key, i(value));
        }
        return jSONObject;
    }

    public static final Object d(Object obj) throws JSONException {
        if (obj instanceof JSONObject) {
            return b((JSONObject) obj);
        }
        if (!(obj instanceof JSONArray)) {
            if (ai1.a(obj, JSONObject.NULL)) {
                return null;
            }
            return obj;
        }
        JSONArray jSONArray = (JSONArray) obj;
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            Object obj2 = jSONArray.get(i);
            obj2.getClass();
            arrayList.add(d(obj2));
        }
        return arrayList;
    }

    public static final Map e(String str) {
        str.getClass();
        JSONObject jSONObjectG = g(str);
        if (jSONObjectG != null) {
            return b(jSONObjectG);
        }
        return null;
    }

    public static final List f(String str) {
        str.getClass();
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                jSONObject.getClass();
                arrayList.add(b(jSONObject));
            }
            return arrayList;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static final JSONObject g(String str) {
        try {
            return new JSONObject(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static final wa h(String str) {
        str.getClass();
        JSONObject jSONObjectG = g(str);
        if (jSONObjectG != null) {
            return sa.a.e(new s3(jSONObjectG));
        }
        return null;
    }

    public static final Object i(Object obj) {
        if (obj == null) {
            Object obj2 = JSONObject.NULL;
            obj2.getClass();
            return obj2;
        }
        if (obj instanceof Map) {
            return c((Map) obj);
        }
        if (!(obj instanceof List)) {
            return obj;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            jSONArray.put(i(it.next()));
        }
        return jSONArray;
    }

    public static final String j(String str, JSONObject jSONObject) {
        str.getClass();
        jSONObject.getClass();
        String string = new JSONObject().put(str, jSONObject).toString();
        string.getClass();
        return string;
    }
}
