package defpackage;

import java.util.Map;
import java.util.Set;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class sa {
    public static final sa a = new sa();
    public static final Set b = iw2.g("meta", "settings", "settingsData", "siteConf", "filters", "script");

    public final boolean a(String str) {
        str.getClass();
        if (str.length() > 0 && !ai1.a(str, ".") && !ai1.a(str, "..")) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '/' && cCharAt != '\\' && cCharAt >= ' ') {
                }
            }
            return true;
        }
        return false;
    }

    public final int b(int i, int i2, int i3) {
        return (i & (~i3)) | (i2 & i3);
    }

    public final qa c(String str) {
        Integer numK;
        str.getClass();
        Map mapE = ua.e(str);
        if (mapE == null) {
            return null;
        }
        Object obj = mapE.get("url");
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 == null) {
            return null;
        }
        Object obj2 = mapE.get("title");
        String str3 = obj2 instanceof String ? (String) obj2 : null;
        if (str3 == null || (numK = r53.k(String.valueOf(mapE.get("order")))) == null) {
            return null;
        }
        int iIntValue = numK.intValue();
        if (str2.length() == 0) {
            return null;
        }
        return new qa(str2, str3, iIntValue);
    }

    public final ta d(String str) {
        long jLongValue;
        str.getClass();
        Map mapE = ua.e(str);
        if (mapE == null) {
            return null;
        }
        Object obj = mapE.get("url");
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 == null) {
            return null;
        }
        Object obj2 = mapE.get("title");
        String str3 = obj2 instanceof String ? (String) obj2 : null;
        if (str3 == null) {
            return null;
        }
        Object obj3 = mapE.get("updated_at");
        if (str2.length() == 0) {
            return null;
        }
        if (obj3 == null) {
            jLongValue = 0;
        } else {
            Long lM = r53.m(obj3.toString());
            if (lM == null) {
                return null;
            }
            jLongValue = lM.longValue();
        }
        return new ta(str2, str3, jLongValue);
    }

    public final wa e(va vaVar) {
        Object objB;
        vaVar.getClass();
        String strA = vaVar.a();
        if (strA == null || !b.contains(strA) || (objB = vaVar.b(strA)) == null) {
            return null;
        }
        return new wa(strA, objB);
    }

    public final int f(int i, boolean z) {
        int i2 = 129231 & i;
        int i3 = 98304 | i2;
        if (z) {
            return 129025 | i2;
        }
        if ((i & 6144) != 0) {
            i3 = i2 | 104448;
        }
        return (i & 24576) != 0 ? i3 | 24576 : i3;
    }

    public final String g(String str, String str2, int i) {
        str.getClass();
        str2.getClass();
        return ua.a(a.j(zg3.a("title", str2), zg3.a("url", str), zg3.a("order", Integer.valueOf(i))));
    }

    public final String h(String str, String str2, long j) {
        str.getClass();
        str2.getClass();
        return ua.a(a.j(zg3.a("title", str2), zg3.a("url", str), zg3.a("updated_at", Long.valueOf(j))));
    }
}
