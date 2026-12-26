package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ns2 {
    public static final Map a = a();

    public static Map a() {
        HashMap map = new HashMap();
        map.put(-1, "gg");
        map.put(-3, "bn");
        map.put(-2, "bd");
        map.put(-10, "dd");
        map.put(-12, "mt");
        map.put(-5, "qh");
        map.put(-4, "sm");
        map.put(-6, "sg");
        map.put(-11, "tt");
        map.put(-9, "sp");
        map.put(-8, "yh");
        map.put(-7, "yd");
        return map;
    }

    public static int b(Map map, String str) {
        if (str == null) {
            str = "";
        }
        int iE = f53.e(str);
        if (iE <= 0) {
            return 0;
        }
        String strD = d(str.substring(0, iE));
        for (Map.Entry entry : map.entrySet()) {
            if (!((String) entry.getValue()).isEmpty() && ((String) entry.getValue()).equals(strD)) {
                return ((Integer) entry.getKey()).intValue();
            }
        }
        return 0;
    }

    public static boolean c(String str) {
        if (str.isEmpty()) {
            return true;
        }
        if (str.codePointCount(0, str.length()) > 16) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static String d(String str) {
        return str == null ? "" : str.trim().toLowerCase(Locale.ROOT);
    }

    public static JSONObject e(r82 r82Var) {
        String strA1 = r82Var.a1();
        if (strA1 == null || strA1.isEmpty()) {
            return new JSONObject();
        }
        try {
            JSONObject jSONObject = new JSONObject(strA1);
            for (Map.Entry entry : a.entrySet()) {
                String string = ((Integer) entry.getKey()).toString();
                if (((String) entry.getValue()).equals(jSONObject.optString(string))) {
                    jSONObject.remove(string);
                }
            }
            return jSONObject;
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    public static Map f(r82 r82Var, Collection collection) {
        Integer num;
        Integer num2;
        JSONObject jSONObjectE = e(r82Var);
        HashMap map = new HashMap();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Integer num3 = (Integer) it.next();
            int iIntValue = num3.intValue();
            String strOptString = jSONObjectE.optString(String.valueOf(iIntValue), "");
            if (!strOptString.isEmpty() && ((num2 = (Integer) map.get(strOptString)) == null || (num2.intValue() < 0 && iIntValue > 0))) {
                map.put(strOptString, num3);
            }
        }
        HashMap map2 = new HashMap();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            Integer num4 = (Integer) it2.next();
            int iIntValue2 = num4.intValue();
            String strOptString2 = jSONObjectE.optString(String.valueOf(iIntValue2), (String) a.get(num4));
            if (strOptString2 != null && !strOptString2.isEmpty() && ((num = (Integer) map.get(strOptString2)) == null || num.intValue() == iIntValue2)) {
                map2.put(num4, strOptString2);
            }
        }
        return map2;
    }

    public static void g(r82 r82Var, int i, String str) {
        JSONObject jSONObjectE = e(r82Var);
        String strValueOf = String.valueOf(i);
        if (str.equals(a.get(Integer.valueOf(i))) || (i > 0 && str.isEmpty())) {
            jSONObjectE.remove(strValueOf);
        } else {
            try {
                jSONObjectE.put(strValueOf, str);
            } catch (JSONException e) {
                throw new IllegalStateException(e);
            }
        }
        r82Var.d1(jSONObjectE.toString());
    }
}
