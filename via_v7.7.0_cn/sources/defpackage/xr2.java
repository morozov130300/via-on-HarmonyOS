package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class xr2 {
    public static Integer a(int i, Map map) {
        if (i < 0) {
            return Integer.valueOf(i);
        }
        if (i > 0) {
            return (Integer) map.get(Integer.valueOf(i));
        }
        return null;
    }

    public static String b(String str, Map map) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet();
        for (String str2 : str.split(",")) {
            try {
                Integer numA = a(Integer.parseInt(str2.trim()), map);
                if (numA != null) {
                    linkedHashSet.add(numA);
                }
            } catch (NumberFormatException unused) {
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Integer num : linkedHashSet) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(num);
        }
        return sb.toString();
    }

    public static String c(String str, Map map) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Integer numA = a(Integer.parseInt(next), map);
                if (numA != null && !jSONObject2.has(String.valueOf(numA))) {
                    jSONObject2.put(String.valueOf(numA), jSONObject.optString(next, ""));
                }
            }
            return jSONObject2.toString();
        } catch (Exception unused) {
            return str;
        }
    }
}
