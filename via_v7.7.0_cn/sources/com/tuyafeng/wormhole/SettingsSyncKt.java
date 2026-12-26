package com.tuyafeng.wormhole;

import defpackage.ai1;
import defpackage.gk1;
import defpackage.iw2;
import defpackage.ix2;
import defpackage.lz;
import defpackage.nq1;
import defpackage.py1;
import defpackage.r53;
import defpackage.sa;
import defpackage.tz;
import defpackage.ua;
import defpackage.w53;
import defpackage.xu;
import defpackage.zg3;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class SettingsSyncKt {
    public static final Set a = iw2.g("settingsData", "siteConf", "script", "filters");

    public static final int f(Map map, String str) {
        Object obj = map.get(str);
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            return number.intValue();
        }
        return 0;
    }

    public static final Map g(ix2 ix2Var, Map map, Map map2, Map map3, Map map4, boolean z) {
        boolean z2;
        Map mapU = kotlin.collections.a.u(map);
        Map mapU2 = u(map2, map);
        Map mapU3 = u(map3, mapU2);
        Iterator it = mapU2.entrySet().iterator();
        while (true) {
            boolean z3 = false;
            z2 = true;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            gk1 gk1Var = (gk1) entry.getKey();
            Map mapQ = (Map) entry.getValue();
            if (z || !ai1.a(map2.get(gk1Var), map3.get(gk1Var))) {
                Map map5 = (Map) map.get(gk1Var);
                Map map6 = (Map) mapU3.get(gk1Var);
                if (map5 != null) {
                    if (z || map6 == null) {
                        if (!z && map4 == null) {
                            z3 = true;
                        }
                        mapQ = q(gk1Var, map5, mapQ, z3);
                    } else {
                        mapQ = m(ix2Var, gk1Var, map6, mapQ, map5);
                    }
                }
                mapU.put(gk1Var, mapQ);
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            gk1 gk1Var2 = (gk1) entry2.getKey();
            Map map7 = (Map) entry2.getValue();
            if (a.contains(gk1Var2.b()) && !map2.containsKey(gk1Var2)) {
                if (!z) {
                    if (map3.containsKey(gk1Var2)) {
                        if (ai1.a(map4 != null ? (Map) map4.get(gk1Var2) : null, map7)) {
                        }
                    }
                }
                mapU.remove(gk1Var2);
            }
        }
        if (!z && map3.isEmpty()) {
            z2 = false;
        }
        k(mapU, 1, "uachoice", mapU2, mapU3, map, z2);
        k(mapU, 2, "search2", mapU2, mapU3, map, z2);
        return mapU;
    }

    public static final Map h(Map map, Map map2, Map map3) {
        Map mapU = kotlin.collections.a.u(map3);
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Object obj = map.get(str);
            if (!map.containsKey(str) || !ai1.a(value, obj)) {
                Object obj2 = map3.get(str);
                if ((obj instanceof Map) && (value instanceof Map) && (obj2 instanceof Map)) {
                    value = h(i(obj), i(value), i(obj2));
                }
                mapU.put(str, value);
            }
        }
        return mapU;
    }

    public static final Map i(Object obj) {
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            return map;
        }
        xu.a("Invalid settings record");
        return null;
    }

    public static final int j(int i, int... iArr) {
        for (int i2 : iArr) {
            if ((i & i2) != 0) {
                i |= i2;
            }
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0087  */
    /* JADX WARN: Code duplicated, block: B:43:0x008f  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public static final void k(Map map, int i, String str, Map map2, Map map3, Map map4, boolean z) {
        Object obj;
        Object obj2;
        gk1 gk1Var = new gk1("settings", "", 0, 4, null);
        Map map5 = (Map) map.get(gk1Var);
        if (map5 == null) {
            return;
        }
        gk1 gk1VarL = l(map2, i);
        Map map6 = (Map) map2.get(gk1Var);
        Object obj3 = map6 != null ? map6.get(str) : null;
        Map map7 = (Map) map3.get(gk1Var);
        boolean z2 = (ai1.a(obj3, map7 != null ? map7.get(str) : null) && ai1.a(gk1VarL, l(map3, i))) ? false : true;
        if (!z || !z2) {
            Map map8 = (Map) map4.get(gk1Var);
            if ((map8 != null ? map8.get(str) : null) != null || l(map4, i) != null) {
                map2 = map4;
            }
        }
        gk1 gk1VarL2 = l(map2, i);
        if (gk1VarL2 == null) {
            Map map9 = (Map) map2.get(gk1Var);
            obj = map9 != null ? map9.get(str) : null;
            if (obj == null) {
                return;
            } else {
                obj2 = obj;
            }
        } else {
            Map map10 = (Map) map.get(gk1VarL2);
            obj2 = map10 != null ? map10.get("id") : null;
            if (obj2 == null) {
                Map map11 = (Map) map2.get(gk1Var);
                if (map11 != null) {
                }
                if (obj == null) {
                    return;
                } else {
                    obj2 = obj;
                }
            }
        }
        if (!ai1.a(map5.get(str), obj2)) {
            map.put(gk1Var, kotlin.collections.a.n(map5, zg3.a(str, obj2)));
        }
        for (Map.Entry entry : map.entrySet()) {
            gk1 gk1Var2 = (gk1) entry.getKey();
            Map map12 = (Map) entry.getValue();
            if (ai1.a(gk1Var2.b(), "settingsData") && f(map12, "type") == i) {
                boolean zA = ai1.a(map12.get("id"), obj2);
                Object obj4 = map12.get("selected");
                Boolean bool = Boolean.TRUE;
                if (zA != ai1.a(obj4, bool)) {
                    map.put(gk1Var2, zA ? kotlin.collections.a.n(map12, zg3.a("selected", bool)) : kotlin.collections.a.k(map12, "selected"));
                }
            }
        }
    }

    public static final gk1 l(Map map, int i) {
        Object next;
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Map.Entry entry = (Map.Entry) next;
            gk1 gk1Var = (gk1) entry.getKey();
            Map map2 = (Map) entry.getValue();
            if (ai1.a(gk1Var.b(), "settingsData") && f(map2, "type") == i && ai1.a(map2.get("selected"), Boolean.TRUE)) {
                break;
            }
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 != null) {
            return (gk1) entry2.getKey();
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final Map m(ix2 ix2Var, gk1 gk1Var, Map map, Map map2, Map map3) {
        Map mapH = h(map, map2, map3);
        String strB = gk1Var.b();
        switch (strB) {
            case "script":
                o(map, map2, mapH, "enabled", "userOverrides");
                if (!ai1.a(map2.get("code"), map.get("code")) || !ai1.a(map2.get("url"), map.get("url"))) {
                    for (String str : lz.k("code", "url", "lastUpdated", "name")) {
                        if (map2.containsKey(str)) {
                            mapH.put(str, map2.get(str));
                        } else {
                            mapH.remove(str);
                        }
                    }
                }
            case "filters":
                o(map, map2, mapH, "enabled");
                return mapH;
            case "settingsData":
                o(map, map2, mapH, "selected");
                return mapH;
            case "siteConf":
                int iJ = j((f(map, "flags") ^ f(map2, "flags")) | (f(map, "enabled") ^ f(map2, "enabled")), 192, 768, 6144, 24576, 98304);
                for (String str2 : lz.k("flags", "enabled")) {
                    int iB = sa.a.b(f(map3, str2), f(map2, str2), iJ);
                    if (ai1.a(str2, "enabled") && iB == 0 && !map2.containsKey(str2)) {
                        mapH.remove(str2);
                    } else if (map3.containsKey(str2) || iB != 0) {
                        mapH.put(str2, Integer.valueOf(iB));
                    }
                }
                if (!ai1.a(map2.get("sharedSite"), Boolean.TRUE)) {
                    mapH.remove("sharedSite");
                }
                o(map, map2, mapH, "textsize", "uachoice", "uastring", "uafallback");
                return mapH;
            case "settings":
                n(map2, map, ix2Var, map3, mapH, "webflag", "sharedWebFlags", 25208955);
                n(map2, map, ix2Var, map3, mapH, "appflag", "sharedAppFlags", 42082);
                n(map2, map, ix2Var, map3, mapH, "searchsuggestion", "sharedSuggestions", 63);
                return mapH;
            default:
                if (strB.equals("script")) {
                    o(map, map2, mapH, "enabled", "userOverrides");
                    if (!ai1.a(map2.get("code"), map.get("code")) || !ai1.a(map2.get("url"), map.get("url"))) {
                        for (String str3 : lz.k("code", "url", "lastUpdated", "name")) {
                            if (map2.containsKey(str3)) {
                                mapH.put(str3, map2.get(str3));
                            } else {
                                mapH.remove(str3);
                            }
                        }
                    }
                }
                return mapH;
        }
    }

    public static final void n(Map map, Map map2, ix2 ix2Var, Map map3, Map map4, String str, String str2, int i) {
        String str3 = map.containsKey(str) ? str : str2;
        if (!map.containsKey(str3) || ai1.a(map.get(str3), map2.get(str3))) {
            return;
        }
        int iF = f(map, str3);
        int iF2 = (map2.containsKey(str3) ? f(map2, str3) : ix2Var.a(str3)) ^ iF;
        if (ai1.a(str, "webflag")) {
            iF2 = j(iF2, 48, 393216, 100663296);
        }
        if (ai1.a(str3, str2)) {
            iF2 &= i;
        }
        int iF3 = map3.containsKey(str) ? f(map3, str) : iF;
        if (map3.containsKey(str2)) {
            iF3 = sa.a.b(iF3, f(map3, str2), i);
        }
        int iB = sa.a.b(iF3, iF, iF2);
        if (map.containsKey(str) || map3.containsKey(str)) {
            map4.put(str, Integer.valueOf(iB));
        }
        if (map.containsKey(str2) || map3.containsKey(str2)) {
            map4.put(str2, Integer.valueOf(iB & i));
        }
    }

    public static final void o(Map map, Map map2, Map map3, String... strArr) {
        for (String str : strArr) {
            if (map.containsKey(str) && !map2.containsKey(str)) {
                map3.remove(str);
            }
        }
    }

    public static final Map p(Map map, Map map2) {
        Map mapU = kotlin.collections.a.u(map);
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Object obj = map.get(str);
            if ((obj instanceof Map) && (value instanceof Map)) {
                value = p(i(obj), i(value));
            }
            mapU.put(str, value);
        }
        return mapU;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:66:0x0124  */
    /* JADX WARN: Code duplicated, block: B:68:0x012a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Map q(gk1 gk1Var, Map map, Map map2, boolean z) {
        Map map3 = z ? map2 : map;
        Map map4 = z ? map : map2;
        Map mapP = p(map3, map4);
        String strB = gk1Var.b();
        switch (strB.hashCode()) {
            case -907685685:
                if (strB.equals("script")) {
                    if (!map4.containsKey("enabled")) {
                        mapP.remove("enabled");
                    }
                }
                break;
            case -854547461:
                if (strB.equals("filters")) {
                    if (!map4.containsKey("enabled")) {
                        mapP.remove("enabled");
                    }
                }
                break;
            case 533878381:
                if (strB.equals("settingsData") && !map4.containsKey("selected")) {
                    mapP.remove("selected");
                }
                break;
            case 674694923:
                if (strB.equals("siteConf")) {
                    if (ai1.a(map4.get("sharedSite"), Boolean.TRUE)) {
                        for (String str : lz.k("flags", "enabled")) {
                            Object obj = map3.get(str);
                            Number number = obj instanceof Number ? (Number) obj : null;
                            int iIntValue = 0;
                            int iIntValue2 = number != null ? number.intValue() : 0;
                            Object obj2 = map4.get(str);
                            Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
                            if (number2 != null) {
                                iIntValue = number2.intValue();
                            }
                            mapP.put(str, Integer.valueOf(sa.a.b(iIntValue2, iIntValue, 129231)));
                        }
                    } else if (!map4.containsKey("enabled")) {
                        mapP.remove("enabled");
                    }
                    Object obj3 = map2.get("sharedSite");
                    Boolean bool = Boolean.TRUE;
                    if (!ai1.a(obj3, bool) || !ai1.a(map.get("sharedSite"), bool)) {
                        mapP.remove("sharedSite");
                    }
                    if (!z) {
                        for (String str2 : lz.k("uachoice", "uastring", "uafallback", "textsize")) {
                            if (!map2.containsKey(str2)) {
                                mapP.remove(str2);
                            }
                        }
                    }
                }
                break;
            case 1434631203:
                if (strB.equals("settings")) {
                    r(mapP, map4, "webflag", "sharedWebFlags", 25208955);
                    r(mapP, map4, "appflag", "sharedAppFlags", 42082);
                    r(mapP, map4, "searchsuggestion", "sharedSuggestions", 63);
                }
                break;
        }
        return mapP;
    }

    public static final void r(Map map, Map map2, String str, String str2, int i) {
        Object obj = map.get(str);
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            int iIntValue = number.intValue();
            Object obj2 = map.get(str2);
            Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
            if (number2 != null) {
                int iIntValue2 = number2.intValue();
                if (!map2.containsKey(str2) || map2.containsKey(str)) {
                    map.put(str2, Integer.valueOf(iIntValue & i));
                } else {
                    map.put(str, Integer.valueOf(sa.a.b(iIntValue, iIntValue2, i)));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:63:0x0109  */
    /* JADX WARN: Code duplicated, block: B:65:0x0111  */
    public static final Map s(String str) {
        String string;
        Object obj;
        Map mapC = nq1.c();
        for (String str2 : w53.f0(str)) {
            if (!w53.Z(str2)) {
                Map mapE = ua.e(str2);
                if (mapE == null) {
                    py1.a("Invalid settings file");
                    return null;
                }
                Map.Entry entry = (Map.Entry) tz.V(mapE.entrySet());
                String str3 = (String) entry.getKey();
                Map mapI = i(entry.getValue());
                switch (str3) {
                    case "script":
                        Object obj2 = mapI.get("scriptId");
                        string = obj2 instanceof String ? (String) obj2 : null;
                        if (string == null) {
                            obj = mapI.get("url");
                            if (obj instanceof String) {
                                string = (String) obj;
                            } else {
                                string = null;
                            }
                        } else {
                            if (string.length() == 0) {
                                string = null;
                            }
                            if (string == null) {
                                obj = mapI.get("url");
                                if (obj instanceof String) {
                                    string = (String) obj;
                                } else {
                                    string = null;
                                }
                            }
                        }
                        break;
                    case "filters":
                        Object obj3 = mapI.get("url");
                        string = obj3 instanceof String ? (String) obj3 : null;
                        break;
                    case "meta":
                        string = "";
                        break;
                    case "settingsData":
                        Object obj4 = mapI.get("type");
                        Number number = obj4 instanceof Number ? (Number) obj4 : null;
                        Integer numValueOf = number != null ? Integer.valueOf(number.intValue()) : null;
                        if (((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 2)) && (mapI.get("content") instanceof String)) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(numValueOf);
                            sb.append(':');
                            sb.append(mapI.get("content"));
                            string = sb.toString();
                        } else {
                            string = null;
                        }
                        break;
                    case "siteConf":
                        string = (String) tz.V(mapI.keySet());
                        break;
                    case "settings":
                        string = "";
                        break;
                    default:
                        string = null;
                        break;
                }
                gk1 gk1Var = string == null ? new gk1("", str2, mapC.size()) : new gk1(str3, string, 0, 4, null);
                if (ai1.a(str3, "siteConf")) {
                    mapI = i(kotlin.collections.a.i(mapI, gk1Var.a()));
                }
                if (ai1.a(str3, "siteConf") && (!(mapI.get("flags") instanceof Number) || (mapI.get("enabled") != null && !(mapI.get("enabled") instanceof Number)))) {
                    py1.a("Failed requirement.");
                    return null;
                }
                mapC.put(gk1Var, mapI);
            }
        }
        if (!mapC.isEmpty()) {
            return nq1.b(mapC);
        }
        py1.a("Empty settings file");
        return null;
    }

    public static final String t(Map map) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            gk1 gk1Var = (gk1) entry.getKey();
            Map mapF = (Map) entry.getValue();
            if (gk1Var.b().length() == 0) {
                sb.append(gk1Var.a());
                sb.append('\n');
            } else {
                String strB = gk1Var.b();
                if (ai1.a(gk1Var.b(), "siteConf")) {
                    mapF = nq1.f(zg3.a(gk1Var.a(), mapF));
                }
                sb.append(ua.a(nq1.f(zg3.a(strB, mapF))));
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:90:0x022f A[PHI: r3
  0x022f: PHI (r3v11 java.lang.Object) = (r3v6 java.lang.Object), (r3v15 java.lang.Object) binds: [B:99:0x024c, B:88:0x022c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r32v0, types: [java.util.Map] */
    public static final Map u(Map map, Map map2) {
        Object objA;
        Map mapE;
        Integer num;
        Integer numV;
        int iIntValue;
        Integer numV2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry : map2.entrySet()) {
            Integer numV3 = ai1.a(((gk1) entry.getKey()).b(), "settingsData") ? v((Map) entry.getValue()) : null;
            if (numV3 != null) {
                linkedHashSet.add(numV3);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 1;
        int i2 = 1;
        for (Map.Entry entry2 : map.entrySet()) {
            gk1 gk1Var = (gk1) entry2.getKey();
            Map map3 = (Map) entry2.getValue();
            if (ai1.a(gk1Var.b(), "settingsData") && (numV = v(map3)) != null) {
                int iIntValue2 = numV.intValue();
                Map map4 = (Map) map2.get(gk1Var);
                if (map4 != null && (numV2 = v(map4)) != null) {
                    iIntValue = numV2.intValue();
                } else if (linkedHashSet.add(numV)) {
                    iIntValue = iIntValue2;
                } else {
                    while (!linkedHashSet.add(Integer.valueOf(i2))) {
                        i2++;
                    }
                    iIntValue = i2;
                }
                if (iIntValue != iIntValue2) {
                    linkedHashMap.put(numV, Integer.valueOf(iIntValue));
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return map;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(nq1.e(map.size()));
        for (Map.Entry entry3 : map.entrySet()) {
            Object key = entry3.getKey();
            gk1 gk1Var2 = (gk1) entry3.getKey();
            Map map5 = (Map) entry3.getValue();
            if (ai1.a(gk1Var2.b(), "settingsData") || ai1.a(gk1Var2.b(), "settings") || ai1.a(gk1Var2.b(), "siteConf")) {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(nq1.e(map5.size()));
                for (Map.Entry entry4 : map5.entrySet()) {
                    Object key2 = entry4.getKey();
                    String str = (String) entry4.getKey();
                    ?? value = entry4.getValue();
                    if (ai1.a(gk1Var2.b(), "settingsData")) {
                        if (ai1.a(str, "id") && (num = (Integer) linkedHashMap.get(v(map5))) != null) {
                            value = num;
                        }
                    } else if (ai1.a(str, "uachoice") || (ai1.a(gk1Var2.b(), "settings") && (ai1.a(str, "duachoice") || ai1.a(str, "search2")))) {
                        Number number = value instanceof Number ? (Number) value : null;
                        objA = (Integer) linkedHashMap.get(number != null ? Integer.valueOf(number.intValue()) : null);
                        if (objA != null) {
                            value = objA;
                        }
                    } else if (ai1.a(gk1Var2.b(), "settings") && ((ai1.a(str, "searchtoolbarorder") || ai1.a(str, "searchtoolbardisabled")) && (value instanceof String))) {
                        CharSequence charSequence = (CharSequence) value;
                        char[] cArr = new char[i];
                        cArr[0] = ',';
                        value = tz.P(w53.x0(charSequence, cArr, false, 0, 6, null), ",", null, null, 0, null, new SettingsSyncKt$wireIds$1$1$1(linkedHashMap), 30, null);
                    } else if (ai1.a(gk1Var2.b(), "settings") && ai1.a(str, "searchshortcuts") && (value instanceof String) && (mapE = ua.e((value = (String) value))) != null) {
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap(nq1.e(mapE.size()));
                        for (Map.Entry entry5 : mapE.entrySet()) {
                            linkedHashMap4.put(w(linkedHashMap, (String) entry5.getKey()), entry5.getValue());
                        }
                        objA = ua.a(linkedHashMap4);
                        if (objA != null) {
                            value = objA;
                        }
                    }
                    linkedHashMap3.put(key2, value);
                    i = 1;
                }
                map5 = linkedHashMap3;
            }
            linkedHashMap2.put(key, map5);
            i = 1;
        }
        return linkedHashMap2;
    }

    public static final Integer v(Map map) {
        Object obj = map.get("id");
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            Integer numValueOf = Integer.valueOf(number.intValue());
            if (numValueOf.intValue() > 0) {
                return numValueOf;
            }
        }
        return null;
    }

    public static final String w(Map map, String str) {
        String string;
        Integer num = (Integer) map.get(r53.k(w53.M0(str).toString()));
        return (num == null || (string = num.toString()) == null) ? str : string;
    }
}
