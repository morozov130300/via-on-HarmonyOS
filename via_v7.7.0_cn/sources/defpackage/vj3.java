package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class vj3 {
    public static Map a(uj3 uj3Var) {
        HashMap map = new HashMap();
        map.put("BRAND_VERSION_LIST", b(uj3Var.d()));
        map.put("FULL_VERSION", uj3Var.f());
        map.put("PLATFORM", uj3Var.h());
        map.put("PLATFORM_VERSION", uj3Var.i());
        map.put("ARCHITECTURE", uj3Var.b());
        map.put("MODEL", uj3Var.g());
        map.put("MOBILE", Boolean.valueOf(uj3Var.j()));
        map.put("BITNESS", Integer.valueOf(uj3Var.c()));
        map.put("WOW64", Boolean.valueOf(uj3Var.k()));
        if (op3.d0.d()) {
            map.put("FORM_FACTORS", c(uj3Var.e()));
        }
        return map;
    }

    public static String[][] b(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        String[][] strArr = (String[][]) Array.newInstance((Class<?>) String.class, list.size(), 3);
        for (int i = 0; i < list.size(); i++) {
            strArr[i][0] = ((uj3.b) list.get(i)).a();
            strArr[i][1] = ((uj3.b) list.get(i)).c();
            strArr[i][2] = ((uj3.b) list.get(i)).b();
        }
        return strArr;
    }

    public static String[] c(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        String[] strArr = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            strArr[i] = (String) list.get(i);
        }
        return strArr;
    }

    public static uj3 d(Map map) {
        uj3.c cVar = new uj3.c();
        Object obj = map.get("BRAND_VERSION_LIST");
        if (obj != null) {
            ArrayList arrayList = new ArrayList();
            for (String[] strArr : (String[][]) obj) {
                arrayList.add(new uj3.b.a().b(strArr[0]).d(strArr[1]).c(strArr[2]).a());
            }
            cVar.d(arrayList);
        }
        String str = (String) map.get("FULL_VERSION");
        if (str != null) {
            cVar.f(str);
        }
        String str2 = (String) map.get("PLATFORM");
        if (str2 != null) {
            cVar.i(str2);
        }
        String str3 = (String) map.get("PLATFORM_VERSION");
        if (str3 != null) {
            cVar.j(str3);
        }
        String str4 = (String) map.get("ARCHITECTURE");
        if (str4 != null) {
            cVar.b(str4);
        }
        String str5 = (String) map.get("MODEL");
        if (str5 != null) {
            cVar.h(str5);
        }
        Boolean bool = (Boolean) map.get("MOBILE");
        if (bool != null) {
            cVar.g(bool.booleanValue());
        }
        Integer num = (Integer) map.get("BITNESS");
        if (num != null) {
            cVar.c(num.intValue());
        }
        Boolean bool2 = (Boolean) map.get("WOW64");
        if (bool2 != null) {
            cVar.k(bool2.booleanValue());
        }
        String[] strArr2 = (String[]) map.get("FORM_FACTORS");
        if (strArr2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (String str6 : strArr2) {
                arrayList2.add(str6);
            }
            cVar.e(arrayList2);
        }
        return cVar.a();
    }
}
