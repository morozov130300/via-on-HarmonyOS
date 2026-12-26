package com.tuyafeng.wormhole;

import com.tuyafeng.wormhole.LegacyBackupFormat;
import defpackage.a63;
import defpackage.ai1;
import defpackage.el1;
import defpackage.fv2;
import defpackage.li;
import defpackage.mz;
import defpackage.nq1;
import defpackage.pv2;
import defpackage.qa;
import defpackage.r53;
import defpackage.rz;
import defpackage.s53;
import defpackage.sa;
import defpackage.tc2;
import defpackage.tz;
import defpackage.ua;
import defpackage.vi;
import defpackage.w53;
import defpackage.w62;
import defpackage.y61;
import defpackage.zg3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.io.encoding.Base64;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class LegacyBackupFormat {
    public static final LegacyBackupFormat a = new LegacyBackupFormat();
    public static final Base64 b = Base64.d.s(Base64.PaddingOption.ABSENT_OPTIONAL);
    public static final Regex c = new Regex("(?<!\\\\)/");

    public static CharSequence a(Map map, li liVar) {
        liVar.getClass();
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        li liVar2 = (li) map.get(liVar.d());
        while (liVar2 != null && linkedHashSet.add(liVar2.b())) {
            arrayList.add(s53.C(liVar2.g(), "/", "\\/", false, 4, null));
            liVar2 = (li) map.get(liVar2.d());
        }
        return ua.a(kotlin.collections.a.j(zg3.a("title", liVar.g()), zg3.a("url", liVar.i()), zg3.a("folder", tz.P(rz.z(arrayList), "/", null, null, 0, null, null, 62, null)), zg3.a("order", Integer.valueOf(liVar.c())), zg3.a("created_at", Long.valueOf(liVar.a())), zg3.a("updated_at", Long.valueOf(liVar.h()))));
    }

    public static CharSequence b(String str) {
        str.getClass();
        return ua.a(nq1.f(zg3.a("url", str)));
    }

    public static boolean c(String str) {
        str.getClass();
        return str.length() > 0;
    }

    public static boolean d(String str) {
        str.getClass();
        return !w53.Z(str);
    }

    public static boolean e(String str) {
        str.getClass();
        return str.length() > 0;
    }

    public static CharSequence f(qa qaVar) {
        qaVar.getClass();
        return sa.a.g(qaVar.c(), qaVar.b(), qaVar.a());
    }

    public static boolean g(String str) {
        str.getClass();
        return str.length() > 0;
    }

    public final String h(String str) throws IOException {
        if (str.length() == 0 || ai1.a(str, "null")) {
            return null;
        }
        try {
            Base64 base64 = b;
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!kotlin.text.a.d(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            return s53.p(Base64.g(base64, sb.toString(), 0, 0, 6, null));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final String i(String str) {
        str.getClass();
        return tz.P(a63.R0(Base64.l(Base64.d, s53.s(str), 0, 0, 6, null), 76), "\n", null, str.length() == 0 ? "" : "\n", 0, null, null, 58, null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0043  */
    /* JADX WARN: Code duplicated, block: B:56:0x0143  */
    /* JADX WARN: Code duplicated, block: B:65:0x0169  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v4, types: [vi] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [kotlin.text.Regex] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final List j(String str) throws IOException {
        List list;
        int iIntValue;
        Object obj;
        long jLongValue;
        long jLongValue2;
        str.getClass();
        String strH = h(str);
        List list2 = null;
        if (strH == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jB = (w62.b() / 1000) - 30;
        Iterator it = pv2.p(w53.f0(strH), new y61() { // from class: bl1
            @Override // defpackage.y61
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(LegacyBackupFormat.d((String) obj2));
            }
        }).iterator();
        long j = jB;
        while (it.hasNext()) {
            Map mapE = ua.e((String) it.next());
            if (mapE == null) {
                list = list2;
            } else {
                Object obj2 = mapE.get("url");
                ?? r5 = obj2 instanceof String ? (String) obj2 : list2;
                if (r5 != 0 && vi.a.g(r5)) {
                    Object obj3 = mapE.get("folder");
                    ?? r6 = obj3 instanceof String ? (String) obj3 : list2;
                    if (r6 == 0 || r6.length() == 0) {
                        list = list2;
                        iIntValue = 0;
                        obj = "";
                    } else {
                        Iterator<String> it2 = c.split(r6, 0).iterator();
                        obj = "";
                        while (it2.hasNext()) {
                            String strC = s53.C(it2.next(), "\\/", "/", false, 4, null);
                            Pair pairA = zg3.a(obj, strC);
                            Object obj4 = linkedHashMap.get(pairA);
                            if (obj4 == null) {
                                String strF = w62.f();
                                arrayList.add(new li(strF, (String) obj, strC, null, linkedHashMap.size() + 1, j, j));
                                linkedHashMap.put(pairA, strF);
                                obj = strF;
                            } else {
                                obj = obj4;
                            }
                            list2 = list2;
                        }
                        list = list2;
                        iIntValue = 0;
                    }
                    String strF2 = w62.f();
                    String str2 = (String) obj;
                    Object obj5 = mapE.get("title");
                    Object obj6 = obj5 instanceof String ? (String) obj5 : list;
                    ?? r17 = obj6 == null ? "" : obj6;
                    Integer numK = r53.k(String.valueOf(mapE.get("order")));
                    if (numK != null) {
                        iIntValue = numK.intValue();
                    }
                    Long lM = r53.m(String.valueOf(mapE.get("created_at")));
                    if (lM != null) {
                        long jLongValue3 = lM.longValue();
                        ?? r1 = lM;
                        if (jLongValue3 == 0) {
                            r1 = list;
                        }
                        if (r1 != 0) {
                            jLongValue = r1.longValue();
                        } else {
                            jLongValue = j;
                        }
                    } else {
                        jLongValue = j;
                    }
                    Long lM2 = r53.m(String.valueOf(mapE.get("updated_at")));
                    if (lM2 != null) {
                        long jLongValue4 = lM2.longValue();
                        ?? r2 = lM2;
                        if (jLongValue4 == 0) {
                            r2 = list;
                        }
                        if (r2 != 0) {
                            jLongValue2 = r2.longValue();
                        } else {
                            jLongValue2 = j;
                        }
                    } else {
                        jLongValue2 = j;
                    }
                    arrayList.add(new li(strF2, str2, r17, r5, iIntValue, jLongValue, jLongValue2));
                    j++;
                } else {
                    list = list2;
                }
            }
            list2 = list;
        }
        return !arrayList.isEmpty() ? arrayList : list2;
    }

    public final List k(String str) throws IOException {
        fv2 fv2VarF0;
        fv2 fv2VarZ;
        fv2 fv2VarX;
        str.getClass();
        String strH = h(str);
        if (strH != null) {
            if (strH.length() <= 0) {
                strH = null;
            }
            if (strH != null && (fv2VarF0 = w53.f0(strH)) != null && (fv2VarZ = pv2.z(fv2VarF0, new y61() { // from class: xk1
                @Override // defpackage.y61
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(LegacyBackupFormat.e((String) obj));
                }
            })) != null && (fv2VarX = pv2.x(fv2VarZ, new LegacyBackupFormat$readFavorites$3(sa.a))) != null) {
                return pv2.A(fv2VarX);
            }
        }
        return null;
    }

    public final Map l(String str) {
        str.getClass();
        return ua.e(str);
    }

    public final Map m(String str) throws IOException {
        str.getClass();
        String strH = h(str);
        if (strH != null) {
            return ua.e(strH);
        }
        return null;
    }

    public final el1 n(String str) throws IOException {
        str.getClass();
        Map mapM = m(str);
        if (mapM == null) {
            return null;
        }
        Object obj = mapM.get("subscribed");
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 == null) {
            str2 = "";
        }
        List listA = pv2.A(pv2.x(pv2.p(w53.f0(str2), new y61() { // from class: yk1
            @Override // defpackage.y61
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(LegacyBackupFormat.c((String) obj2));
            }
        }), LegacyBackupFormat$readRules$subscriptions$2.INSTANCE));
        Object obj2 = mapM.get("custom");
        return new el1(obj2 instanceof String ? (String) obj2 : null, listA);
    }

    public final List o(String str) throws IOException {
        str.getClass();
        String strH = h(str);
        if (strH != null) {
            if (strH.length() <= 0) {
                strH = null;
            }
            if (strH != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = pv2.z(w53.f0(strH), new y61() { // from class: dl1
                    @Override // defpackage.y61
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(LegacyBackupFormat.g((String) obj));
                    }
                }).iterator();
                while (it.hasNext()) {
                    Map mapE = ua.e((String) it.next());
                    if (mapE == null) {
                        return null;
                    }
                    arrayList.add(mapE);
                }
                return arrayList;
            }
        }
        return null;
    }

    public final List p(String str) throws IOException {
        str.getClass();
        String strH = h(str);
        if (strH != null) {
            return ua.f(strH);
        }
        return null;
    }

    public final String q(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((li) obj).i() == null) {
                arrayList.add(obj);
            }
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap(tc2.a(nq1.e(mz.o(arrayList, 10)), 16));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            linkedHashMap.put(((li) obj2).b(), obj2);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list) {
            if (((li) obj3).i() != null) {
                arrayList2.add(obj3);
            }
        }
        return i(tz.P(arrayList2, "\n", null, null, 0, null, new y61() { // from class: zk1
            @Override // defpackage.y61
            public final Object invoke(Object obj4) {
                return LegacyBackupFormat.a(linkedHashMap, (li) obj4);
            }
        }, 30, null));
    }

    public final String r(List list) {
        list.getClass();
        return i(tz.P(list, "\n", null, null, 0, null, new y61() { // from class: cl1
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return LegacyBackupFormat.f((qa) obj);
            }
        }, 30, null));
    }

    public final String s(Map map) {
        map.getClass();
        return ua.a(map);
    }

    public final String t(Map map) {
        map.getClass();
        return i(ua.a(map));
    }

    public final String u(String str, List list) {
        list.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null && str.length() != 0) {
            linkedHashMap.put("custom", str);
        }
        if (!list.isEmpty()) {
            linkedHashMap.put("subscribed", tz.P(list, "\n", null, null, 0, null, new y61() { // from class: al1
                @Override // defpackage.y61
                public final Object invoke(Object obj) {
                    return LegacyBackupFormat.b((String) obj);
                }
            }, 30, null));
        }
        return linkedHashMap.isEmpty() ? "" : t(linkedHashMap);
    }
}
