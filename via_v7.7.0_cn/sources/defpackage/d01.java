package defpackage;

import com.tuyafeng.wormhole.SyncMode;
import com.tuyafeng.wormhole.WebDavException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class d01 {
    public static final d01 a = new d01();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SyncMode.values().length];
            try {
                iArr[SyncMode.PUSH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SyncMode.PULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SyncMode.SYNC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static String a(String str) {
        return w3.d(str);
    }

    public static String b(Map map) {
        return h01.i(map);
    }

    public static String c(io3 io3Var, String str, String str2) {
        return oo3.a(io3Var, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(Ref$ObjectRef ref$ObjectRef, String str, sk1 sk1Var, boolean z, sk1 sk1Var2, sk1 sk1Var3) {
        Map mapL = kotlin.collections.a.l(zg3.a("base", h(sk1Var)));
        String str2 = (String) ref$ObjectRef.element;
        if (str2 != null) {
            mapL.put("etag", str2);
            mapL.put("digest", z ? f(sk1Var2) : g(sk1Var3));
        }
        w3.f(str, ua.a(mapL));
    }

    public static final String f(sk1 sk1Var) {
        return (String) sk1Var.getValue();
    }

    public static final String g(sk1 sk1Var) {
        return (String) sk1Var.getValue();
    }

    public static final String h(sk1 sk1Var) {
        return (String) sk1Var.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x01fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:122:0x0203  */
    /* JADX WARN: Code duplicated, block: B:124:0x0209  */
    /* JADX WARN: Code duplicated, block: B:126:0x020f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0211  */
    /* JADX WARN: Code duplicated, block: B:129:0x0214  */
    /* JADX WARN: Code duplicated, block: B:137:0x0228  */
    /* JADX WARN: Code duplicated, block: B:140:0x022f  */
    /* JADX WARN: Code duplicated, block: B:142:0x0233  */
    /* JADX WARN: Code duplicated, block: B:145:0x0240  */
    /* JADX WARN: Code duplicated, block: B:147:0x0244  */
    /* JADX WARN: Code duplicated, block: B:151:0x026a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:154:0x0280  */
    /* JADX WARN: Code duplicated, block: B:156:0x0284  */
    /* JADX WARN: Code duplicated, block: B:166:0x029d  */
    /* JADX WARN: Code duplicated, block: B:168:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:171:0x030c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0320  */
    /* JADX WARN: Code duplicated, block: B:179:0x033a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:189:0x0366 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x0368  */
    /* JADX WARN: Code duplicated, block: B:193:0x0376  */
    /* JADX WARN: Code duplicated, block: B:195:0x037a  */
    /* JADX WARN: Code duplicated, block: B:197:0x037e  */
    /* JADX WARN: Code duplicated, block: B:201:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:211:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:213:0x03da  */
    /* JADX WARN: Code duplicated, block: B:216:0x03ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:217:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:220:0x03fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:228:0x041f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0098  */
    /* JADX WARN: Code duplicated, block: B:78:0x0131  */
    /* JADX WARN: Code duplicated, block: B:81:0x0146 A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.String] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final boolean d(yn3 yn3Var, String str, final String str2, String str3, i01 i01Var, SyncMode syncMode) throws WebDavException {
        Map map;
        Map mapH;
        String str4;
        String str5;
        io3 io3Var;
        Map map2;
        boolean z;
        Map mapH2;
        Object obj;
        String str6;
        Object obj2;
        Map mapG;
        Map mapH3;
        int i;
        final Map map3;
        boolean z2;
        char c;
        boolean z3;
        sk1 sk1VarA;
        Ref$ObjectRef ref$ObjectRef;
        boolean z4;
        sk1 sk1VarA2;
        sk1 sk1Var;
        Object obj3;
        String strA;
        String strF;
        String str7;
        Map mapL;
        sk1 sk1Var2;
        String str8;
        String str9;
        SyncMode syncMode2;
        String str10;
        boolean z5;
        Map map4;
        Map map5;
        Map map6;
        String str11;
        Ref$ObjectRef ref$ObjectRef2;
        SyncMode syncMode3;
        String str12;
        io3 io3Var2;
        List listJ = i01Var.j();
        LinkedHashMap linkedHashMap = new LinkedHashMap(tc2.a(nq1.e(mz.o(listJ, 10)), 16));
        for (Object obj4 : listJ) {
            linkedHashMap.put(((qa) obj4).c(), obj4);
        }
        String strC = w3.c(str3);
        if (strC != null) {
            Map mapE = ua.e(strC);
            if (mapE == null) {
                py1.a("Invalid favorites sync state");
                return false;
            }
            map = mapE;
        } else {
            map = null;
        }
        if (map != null) {
            Object obj5 = map.get("base");
            obj5.getClass();
            mapH = h01.h((String) obj5);
        } else {
            mapH = null;
        }
        if (mapH == null) {
            mapH = kotlin.collections.a.h();
        }
        String str13 = (String) (map != null ? map.get("id") : null);
        Object obj6 = map != null ? map.get("digest") : null;
        final String str14 = obj6 instanceof String ? (String) obj6 : null;
        if (str13 != null || str14 == null) {
            str4 = null;
        } else {
            Object obj7 = map.get("etag");
            if (obj7 instanceof String) {
                str4 = (String) obj7;
            } else {
                str4 = null;
            }
        }
        SyncMode syncMode4 = SyncMode.PULL;
        final io3 io3VarG = yn3Var.g(str, str2, syncMode != syncMode4, str4);
        SyncMode syncMode5 = SyncMode.SYNC;
        if (syncMode == syncMode5 && io3VarG.f()) {
            str5 = str4;
            if (listJ.size() == linkedHashMap.size() && ai1.a(linkedHashMap, mapH)) {
                return true;
            }
        } else {
            str5 = str4;
        }
        sk1 sk1VarA3 = kotlin.a.a(new w61() { // from class: a01
            @Override // defpackage.w61
            public final Object invoke() {
                return d01.c(io3VarG, str2, str14);
            }
        });
        if (syncMode == syncMode5 && str13 != null) {
            io3Var = io3VarG;
            map2 = mapH;
            if (ai1.a(map.get("push"), Boolean.TRUE) && ai1.a(map.get("before"), g(sk1VarA3))) {
                z = true;
            }
            if (!io3Var.c() && syncMode != SyncMode.PUSH && !z) {
                if (io3Var.f()) {
                    mapH2 = map2;
                } else {
                    String strC2 = w3.c(str2);
                    if (strC2 == null) {
                        xu.a("Required value was null.");
                        return false;
                    }
                    mapH2 = h01.h(strC2);
                }
                if (str13 == null && syncMode == syncMode5) {
                    Object obj8 = map.get("target");
                    obj8.getClass();
                    mapH3 = h01.h((String) obj8);
                    Object obj9 = map.get("original");
                    obj9.getClass();
                    obj = "target";
                    Map mapH4 = h01.h((String) obj9);
                    mapG = (ai1.a(mapH4, mapH3) || i01Var.b(str3, str13)) ? linkedHashMap : h01.g(mapH4, mapH3, linkedHashMap);
                    Object obj10 = map.get("confirmed");
                    str6 = str13;
                    Boolean bool = Boolean.TRUE;
                    boolean z6 = ai1.a(obj10, bool) || (!z && io3Var.c() && ai1.a(mapH2, mapH3));
                    Object obj11 = map.get("observed");
                    obj11.getClass();
                    boolean z7 = z6;
                    Map mapH5 = h01.h((String) obj11);
                    if (z7) {
                        obj2 = "before";
                    } else {
                        obj2 = "before";
                        if (!ai1.a(map.get("before"), g(sk1VarA3)) && io3Var.c() && (ai1.a(map.get("push"), bool) || !ai1.a(h01.g(mapH3, mapG, mapH2), h01.g(mapH5, mapG, mapH2)))) {
                            xu.a("Remote favorites changed after an interrupted upload. Choose download or upload.");
                            return false;
                        }
                    }
                    if (!z7) {
                        mapH3 = mapH5;
                    }
                } else {
                    obj = "target";
                    str6 = str13;
                    obj2 = "before";
                    mapG = linkedHashMap;
                    mapH3 = map2;
                }
                i = a.a[syncMode.ordinal()];
                if (i == 1) {
                    map3 = linkedHashMap;
                } else if (i == 2) {
                    map3 = mapH2;
                } else {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (io3Var.c()) {
                        mapG = h01.g(mapH3, mapG, mapH2);
                    }
                    map3 = mapG;
                }
                if (syncMode != syncMode4 || (syncMode != SyncMode.PUSH && io3Var.c() && z == 0 && ai1.a(mapH2, map3))) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (ai1.a(linkedHashMap, map3)) {
                    if (syncMode != SyncMode.PUSH) {
                        c = 3;
                        if (listJ.size() != linkedHashMap.size()) {
                        }
                        sk1VarA = kotlin.a.a(new w61() { // from class: b01
                            @Override // defpackage.w61
                            public final Object invoke() {
                                return d01.b(map3);
                            }
                        });
                        ref$ObjectRef = new Ref$ObjectRef();
                        z4 = z2;
                        ref$ObjectRef.element = io3Var.b();
                        sk1VarA2 = kotlin.a.a(new w61() { // from class: c01
                            @Override // defpackage.w61
                            public final Object invoke() {
                                return d01.a(str2);
                            }
                        });
                        if (!z4 || z3) {
                            sk1Var = sk1VarA2;
                            if (!z4 && syncMode != SyncMode.PUSH && io3Var.c() && io3Var.b() == null) {
                                xu.a("Safe favorites upload requires a strong ETag. Use manual upload to replace the remote file.");
                                return false;
                            }
                            if (strC == null) {
                                obj3 = "base";
                                strA = ua.a(nq1.f(zg3.a(obj3, "")));
                            } else {
                                obj3 = "base";
                                strA = strC;
                            }
                            Map map7 = mapH2;
                            strF = w62.f();
                            str7 = strA;
                            Pair pairA = zg3.a(obj3, h01.i(mapH3));
                            Pair pairA2 = zg3.a("id", strF);
                            Pair pairA3 = zg3.a("original", h01.i(linkedHashMap));
                            Pair pairA4 = zg3.a(obj, h(sk1VarA));
                            Pair pairA5 = zg3.a("confirmed", Boolean.valueOf(!z4));
                            Pair[] pairArr = new Pair[5];
                            pairArr[0] = pairA;
                            pairArr[1] = pairA2;
                            pairArr[2] = pairA3;
                            pairArr[c] = pairA4;
                            pairArr[4] = pairA5;
                            mapL = kotlin.collections.a.l(pairArr);
                            mapL.put("observed", h01.i(map7));
                            if (z4) {
                                mapL.put(obj2, g(sk1VarA3));
                                w3.f(str2, h(sk1VarA));
                                if (syncMode == SyncMode.PUSH && io3Var.c() && ai1.a(f(sk1Var), g(sk1VarA3))) {
                                    if (!ai1.a(mapH3, map3) && str6 == null && map != null && ai1.a(ref$ObjectRef.element, str5)) {
                                        return true;
                                    }
                                    e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                                    return true;
                                }
                            }
                            sk1Var2 = sk1VarA;
                            str8 = str5;
                            str9 = str3;
                            syncMode2 = SyncMode.PUSH;
                            if (syncMode != syncMode2 || z != 0) {
                                mapL.put("push", Boolean.TRUE);
                            }
                            w3.f(str9, ua.a(mapL));
                            if (z4) {
                                if (syncMode == syncMode2) {
                                    io3Var2 = null;
                                } else {
                                    io3Var2 = io3Var;
                                }
                                boolean z8 = z3;
                                syncMode3 = syncMode4;
                                io3 io3Var3 = io3Var2;
                                z5 = z8;
                                str10 = str8;
                                map4 = mapH3;
                                map6 = map3;
                                str12 = strF;
                                str11 = str7;
                                map5 = map;
                                ref$ObjectRef2 = ref$ObjectRef;
                                try {
                                    ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var3, (16 & 16) != 0);
                                    if (z5) {
                                        mapL.put("confirmed", Boolean.TRUE);
                                        w3.f(str9, ua.a(mapL));
                                    }
                                } catch (WebDavException e) {
                                    if (e.getStatus() != 412) {
                                        throw e;
                                    }
                                    w3.f(str9, str11);
                                    return false;
                                }
                            } else {
                                str10 = str8;
                                z5 = z3;
                                map4 = mapH3;
                                map5 = map;
                                map6 = map3;
                                str11 = str7;
                                ref$ObjectRef2 = ref$ObjectRef;
                                syncMode3 = syncMode4;
                                str12 = strF;
                            }
                            if (z5 && !i01Var.i(listJ, tz.b0(map6.values()), str9, str12)) {
                                if (syncMode != syncMode3) {
                                    return false;
                                }
                                w3.f(str9, str11);
                                xu.a("Local favorites changed during synchronization");
                                return false;
                            }
                        } else {
                            sk1Var = sk1VarA2;
                            sk1Var2 = sk1VarA;
                            z5 = z3;
                            map4 = mapH3;
                            map6 = map3;
                            str10 = str5;
                            map5 = map;
                            ref$ObjectRef2 = ref$ObjectRef;
                            str9 = str3;
                        }
                        if (str6 == null && map5 != null && ai1.a(map4, map6) && !z4 && !z5) {
                            if (ai1.a(str10, ref$ObjectRef2.element)) {
                                return true;
                            }
                        }
                        e(ref$ObjectRef2, str9, sk1Var2, z4, sk1Var, sk1VarA3);
                        return true;
                    }
                    c = 3;
                    z3 = false;
                    sk1VarA = kotlin.a.a(new w61() { // from class: b01
                        @Override // defpackage.w61
                        public final Object invoke() {
                            return d01.b(map3);
                        }
                    });
                    ref$ObjectRef = new Ref$ObjectRef();
                    z4 = z2;
                    ref$ObjectRef.element = io3Var.b();
                    sk1VarA2 = kotlin.a.a(new w61() { // from class: c01
                        @Override // defpackage.w61
                        public final Object invoke() {
                            return d01.a(str2);
                        }
                    });
                    if (z4) {
                        sk1Var = sk1VarA2;
                        if (!z4) {
                        }
                        if (strC == null) {
                            obj3 = "base";
                            strA = ua.a(nq1.f(zg3.a(obj3, "")));
                        } else {
                            obj3 = "base";
                            strA = strC;
                        }
                        Map map8 = mapH2;
                        strF = w62.f();
                        str7 = strA;
                        Pair pairA6 = zg3.a(obj3, h01.i(mapH3));
                        Pair pairA7 = zg3.a("id", strF);
                        Pair pairA8 = zg3.a("original", h01.i(linkedHashMap));
                        Pair pairA9 = zg3.a(obj, h(sk1VarA));
                        Pair pairA10 = zg3.a("confirmed", Boolean.valueOf(!z4));
                        Pair[] pairArr2 = new Pair[5];
                        pairArr2[0] = pairA6;
                        pairArr2[1] = pairA7;
                        pairArr2[2] = pairA8;
                        pairArr2[c] = pairA9;
                        pairArr2[4] = pairA10;
                        mapL = kotlin.collections.a.l(pairArr2);
                        mapL.put("observed", h01.i(map8));
                        if (z4) {
                            mapL.put(obj2, g(sk1VarA3));
                            w3.f(str2, h(sk1VarA));
                            if (syncMode == SyncMode.PUSH) {
                                if (!ai1.a(mapH3, map3)) {
                                }
                                e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                                return true;
                            }
                        }
                        sk1Var2 = sk1VarA;
                        str8 = str5;
                        str9 = str3;
                        syncMode2 = SyncMode.PUSH;
                        if (syncMode != syncMode2) {
                            mapL.put("push", Boolean.TRUE);
                        } else {
                            mapL.put("push", Boolean.TRUE);
                        }
                        w3.f(str9, ua.a(mapL));
                        if (z4) {
                            if (syncMode == syncMode2) {
                                io3Var2 = null;
                            } else {
                                io3Var2 = io3Var;
                            }
                            boolean z9 = z3;
                            syncMode3 = syncMode4;
                            io3 io3Var4 = io3Var2;
                            z5 = z9;
                            str10 = str8;
                            map4 = mapH3;
                            map6 = map3;
                            str12 = strF;
                            str11 = str7;
                            map5 = map;
                            ref$ObjectRef2 = ref$ObjectRef;
                            ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var4, (16 & 16) != 0);
                            if (z5) {
                                mapL.put("confirmed", Boolean.TRUE);
                                w3.f(str9, ua.a(mapL));
                            }
                        } else {
                            str10 = str8;
                            z5 = z3;
                            map4 = mapH3;
                            map5 = map;
                            map6 = map3;
                            str11 = str7;
                            ref$ObjectRef2 = ref$ObjectRef;
                            syncMode3 = syncMode4;
                            str12 = strF;
                        }
                        if (z5) {
                            if (syncMode != syncMode3) {
                                return false;
                            }
                            w3.f(str9, str11);
                            xu.a("Local favorites changed during synchronization");
                            return false;
                        }
                    } else {
                        sk1Var = sk1VarA2;
                        if (!z4) {
                        }
                        if (strC == null) {
                            obj3 = "base";
                            strA = ua.a(nq1.f(zg3.a(obj3, "")));
                        } else {
                            obj3 = "base";
                            strA = strC;
                        }
                        Map map9 = mapH2;
                        strF = w62.f();
                        str7 = strA;
                        Pair pairA11 = zg3.a(obj3, h01.i(mapH3));
                        Pair pairA12 = zg3.a("id", strF);
                        Pair pairA13 = zg3.a("original", h01.i(linkedHashMap));
                        Pair pairA14 = zg3.a(obj, h(sk1VarA));
                        Pair pairA15 = zg3.a("confirmed", Boolean.valueOf(!z4));
                        Pair[] pairArr3 = new Pair[5];
                        pairArr3[0] = pairA11;
                        pairArr3[1] = pairA12;
                        pairArr3[2] = pairA13;
                        pairArr3[c] = pairA14;
                        pairArr3[4] = pairA15;
                        mapL = kotlin.collections.a.l(pairArr3);
                        mapL.put("observed", h01.i(map9));
                        if (z4) {
                            mapL.put(obj2, g(sk1VarA3));
                            w3.f(str2, h(sk1VarA));
                            if (syncMode == SyncMode.PUSH) {
                                if (!ai1.a(mapH3, map3)) {
                                }
                                e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                                return true;
                            }
                        }
                        sk1Var2 = sk1VarA;
                        str8 = str5;
                        str9 = str3;
                        syncMode2 = SyncMode.PUSH;
                        if (syncMode != syncMode2) {
                            mapL.put("push", Boolean.TRUE);
                        } else {
                            mapL.put("push", Boolean.TRUE);
                        }
                        w3.f(str9, ua.a(mapL));
                        if (z4) {
                            if (syncMode == syncMode2) {
                                io3Var2 = null;
                            } else {
                                io3Var2 = io3Var;
                            }
                            boolean z10 = z3;
                            syncMode3 = syncMode4;
                            io3 io3Var5 = io3Var2;
                            z5 = z10;
                            str10 = str8;
                            map4 = mapH3;
                            map6 = map3;
                            str12 = strF;
                            str11 = str7;
                            map5 = map;
                            ref$ObjectRef2 = ref$ObjectRef;
                            ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var5, (16 & 16) != 0);
                            if (z5) {
                                mapL.put("confirmed", Boolean.TRUE);
                                w3.f(str9, ua.a(mapL));
                            }
                        } else {
                            str10 = str8;
                            z5 = z3;
                            map4 = mapH3;
                            map5 = map;
                            map6 = map3;
                            str11 = str7;
                            ref$ObjectRef2 = ref$ObjectRef;
                            syncMode3 = syncMode4;
                            str12 = strF;
                        }
                        if (z5) {
                            if (syncMode != syncMode3) {
                                return false;
                            }
                            w3.f(str9, str11);
                            xu.a("Local favorites changed during synchronization");
                            return false;
                        }
                    }
                    if (str6 == null) {
                        if (ai1.a(str10, ref$ObjectRef2.element)) {
                            return true;
                        }
                    }
                    e(ref$ObjectRef2, str9, sk1Var2, z4, sk1Var, sk1VarA3);
                    return true;
                }
                c = 3;
                z3 = true;
                sk1VarA = kotlin.a.a(new w61() { // from class: b01
                    @Override // defpackage.w61
                    public final Object invoke() {
                        return d01.b(map3);
                    }
                });
                ref$ObjectRef = new Ref$ObjectRef();
                z4 = z2;
                ref$ObjectRef.element = io3Var.b();
                sk1VarA2 = kotlin.a.a(new w61() { // from class: c01
                    @Override // defpackage.w61
                    public final Object invoke() {
                        return d01.a(str2);
                    }
                });
                if (z4) {
                    sk1Var = sk1VarA2;
                    if (!z4) {
                    }
                    if (strC == null) {
                        obj3 = "base";
                        strA = ua.a(nq1.f(zg3.a(obj3, "")));
                    } else {
                        obj3 = "base";
                        strA = strC;
                    }
                    Map map10 = mapH2;
                    strF = w62.f();
                    str7 = strA;
                    Pair pairA16 = zg3.a(obj3, h01.i(mapH3));
                    Pair pairA17 = zg3.a("id", strF);
                    Pair pairA18 = zg3.a("original", h01.i(linkedHashMap));
                    Pair pairA19 = zg3.a(obj, h(sk1VarA));
                    Pair pairA110 = zg3.a("confirmed", Boolean.valueOf(!z4));
                    Pair[] pairArr4 = new Pair[5];
                    pairArr4[0] = pairA16;
                    pairArr4[1] = pairA17;
                    pairArr4[2] = pairA18;
                    pairArr4[c] = pairA19;
                    pairArr4[4] = pairA110;
                    mapL = kotlin.collections.a.l(pairArr4);
                    mapL.put("observed", h01.i(map10));
                    if (z4) {
                        mapL.put(obj2, g(sk1VarA3));
                        w3.f(str2, h(sk1VarA));
                        if (syncMode == SyncMode.PUSH) {
                            if (!ai1.a(mapH3, map3)) {
                            }
                            e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                            return true;
                        }
                    }
                    sk1Var2 = sk1VarA;
                    str8 = str5;
                    str9 = str3;
                    syncMode2 = SyncMode.PUSH;
                    if (syncMode != syncMode2) {
                        mapL.put("push", Boolean.TRUE);
                    } else {
                        mapL.put("push", Boolean.TRUE);
                    }
                    w3.f(str9, ua.a(mapL));
                    if (z4) {
                        if (syncMode == syncMode2) {
                            io3Var2 = null;
                        } else {
                            io3Var2 = io3Var;
                        }
                        boolean z11 = z3;
                        syncMode3 = syncMode4;
                        io3 io3Var6 = io3Var2;
                        z5 = z11;
                        str10 = str8;
                        map4 = mapH3;
                        map6 = map3;
                        str12 = strF;
                        str11 = str7;
                        map5 = map;
                        ref$ObjectRef2 = ref$ObjectRef;
                        ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var6, (16 & 16) != 0);
                        if (z5) {
                            mapL.put("confirmed", Boolean.TRUE);
                            w3.f(str9, ua.a(mapL));
                        }
                    } else {
                        str10 = str8;
                        z5 = z3;
                        map4 = mapH3;
                        map5 = map;
                        map6 = map3;
                        str11 = str7;
                        ref$ObjectRef2 = ref$ObjectRef;
                        syncMode3 = syncMode4;
                        str12 = strF;
                    }
                    if (z5) {
                        if (syncMode != syncMode3) {
                            return false;
                        }
                        w3.f(str9, str11);
                        xu.a("Local favorites changed during synchronization");
                        return false;
                    }
                } else {
                    sk1Var = sk1VarA2;
                    if (!z4) {
                    }
                    if (strC == null) {
                        obj3 = "base";
                        strA = ua.a(nq1.f(zg3.a(obj3, "")));
                    } else {
                        obj3 = "base";
                        strA = strC;
                    }
                    Map map11 = mapH2;
                    strF = w62.f();
                    str7 = strA;
                    Pair pairA111 = zg3.a(obj3, h01.i(mapH3));
                    Pair pairA112 = zg3.a("id", strF);
                    Pair pairA113 = zg3.a("original", h01.i(linkedHashMap));
                    Pair pairA114 = zg3.a(obj, h(sk1VarA));
                    Pair pairA115 = zg3.a("confirmed", Boolean.valueOf(!z4));
                    Pair[] pairArr5 = new Pair[5];
                    pairArr5[0] = pairA111;
                    pairArr5[1] = pairA112;
                    pairArr5[2] = pairA113;
                    pairArr5[c] = pairA114;
                    pairArr5[4] = pairA115;
                    mapL = kotlin.collections.a.l(pairArr5);
                    mapL.put("observed", h01.i(map11));
                    if (z4) {
                        mapL.put(obj2, g(sk1VarA3));
                        w3.f(str2, h(sk1VarA));
                        if (syncMode == SyncMode.PUSH) {
                            if (!ai1.a(mapH3, map3)) {
                            }
                            e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                            return true;
                        }
                    }
                    sk1Var2 = sk1VarA;
                    str8 = str5;
                    str9 = str3;
                    syncMode2 = SyncMode.PUSH;
                    if (syncMode != syncMode2) {
                        mapL.put("push", Boolean.TRUE);
                    } else {
                        mapL.put("push", Boolean.TRUE);
                    }
                    w3.f(str9, ua.a(mapL));
                    if (z4) {
                        if (syncMode == syncMode2) {
                            io3Var2 = null;
                        } else {
                            io3Var2 = io3Var;
                        }
                        boolean z12 = z3;
                        syncMode3 = syncMode4;
                        io3 io3Var7 = io3Var2;
                        z5 = z12;
                        str10 = str8;
                        map4 = mapH3;
                        map6 = map3;
                        str12 = strF;
                        str11 = str7;
                        map5 = map;
                        ref$ObjectRef2 = ref$ObjectRef;
                        ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var7, (16 & 16) != 0);
                        if (z5) {
                            mapL.put("confirmed", Boolean.TRUE);
                            w3.f(str9, ua.a(mapL));
                        }
                    } else {
                        str10 = str8;
                        z5 = z3;
                        map4 = mapH3;
                        map5 = map;
                        map6 = map3;
                        str11 = str7;
                        ref$ObjectRef2 = ref$ObjectRef;
                        syncMode3 = syncMode4;
                        str12 = strF;
                    }
                    if (z5) {
                        if (syncMode != syncMode3) {
                            return false;
                        }
                        w3.f(str9, str11);
                        xu.a("Local favorites changed during synchronization");
                        return false;
                    }
                }
                if (str6 == null) {
                    if (ai1.a(str10, ref$ObjectRef2.element)) {
                        return true;
                    }
                }
                e(ref$ObjectRef2, str9, sk1Var2, z4, sk1Var, sk1VarA3);
                return true;
            }
            mapH2 = kotlin.collections.a.h();
            if (str13 == null) {
                obj = "target";
                str6 = str13;
                obj2 = "before";
                mapG = linkedHashMap;
                mapH3 = map2;
            } else {
                obj = "target";
                str6 = str13;
                obj2 = "before";
                mapG = linkedHashMap;
                mapH3 = map2;
            }
            i = a.a[syncMode.ordinal()];
            if (i == 1) {
                map3 = linkedHashMap;
            } else if (i == 2) {
                map3 = mapH2;
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (io3Var.c()) {
                    mapG = h01.g(mapH3, mapG, mapH2);
                }
                map3 = mapG;
            }
            if (syncMode != syncMode4) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (ai1.a(linkedHashMap, map3)) {
                if (syncMode != SyncMode.PUSH) {
                    c = 3;
                    if (listJ.size() != linkedHashMap.size()) {
                    }
                    sk1VarA = kotlin.a.a(new w61() { // from class: b01
                        @Override // defpackage.w61
                        public final Object invoke() {
                            return d01.b(map3);
                        }
                    });
                    ref$ObjectRef = new Ref$ObjectRef();
                    z4 = z2;
                    ref$ObjectRef.element = io3Var.b();
                    sk1VarA2 = kotlin.a.a(new w61() { // from class: c01
                        @Override // defpackage.w61
                        public final Object invoke() {
                            return d01.a(str2);
                        }
                    });
                    if (z4) {
                        sk1Var = sk1VarA2;
                        if (!z4) {
                        }
                        if (strC == null) {
                            obj3 = "base";
                            strA = ua.a(nq1.f(zg3.a(obj3, "")));
                        } else {
                            obj3 = "base";
                            strA = strC;
                        }
                        Map map12 = mapH2;
                        strF = w62.f();
                        str7 = strA;
                        Pair pairA116 = zg3.a(obj3, h01.i(mapH3));
                        Pair pairA117 = zg3.a("id", strF);
                        Pair pairA118 = zg3.a("original", h01.i(linkedHashMap));
                        Pair pairA119 = zg3.a(obj, h(sk1VarA));
                        Pair pairA1110 = zg3.a("confirmed", Boolean.valueOf(!z4));
                        Pair[] pairArr6 = new Pair[5];
                        pairArr6[0] = pairA116;
                        pairArr6[1] = pairA117;
                        pairArr6[2] = pairA118;
                        pairArr6[c] = pairA119;
                        pairArr6[4] = pairA1110;
                        mapL = kotlin.collections.a.l(pairArr6);
                        mapL.put("observed", h01.i(map12));
                        if (z4) {
                            mapL.put(obj2, g(sk1VarA3));
                            w3.f(str2, h(sk1VarA));
                            if (syncMode == SyncMode.PUSH) {
                                if (!ai1.a(mapH3, map3)) {
                                }
                                e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                                return true;
                            }
                        }
                        sk1Var2 = sk1VarA;
                        str8 = str5;
                        str9 = str3;
                        syncMode2 = SyncMode.PUSH;
                        if (syncMode != syncMode2) {
                            mapL.put("push", Boolean.TRUE);
                        } else {
                            mapL.put("push", Boolean.TRUE);
                        }
                        w3.f(str9, ua.a(mapL));
                        if (z4) {
                            if (syncMode == syncMode2) {
                                io3Var2 = null;
                            } else {
                                io3Var2 = io3Var;
                            }
                            boolean z13 = z3;
                            syncMode3 = syncMode4;
                            io3 io3Var8 = io3Var2;
                            z5 = z13;
                            str10 = str8;
                            map4 = mapH3;
                            map6 = map3;
                            str12 = strF;
                            str11 = str7;
                            map5 = map;
                            ref$ObjectRef2 = ref$ObjectRef;
                            ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var8, (16 & 16) != 0);
                            if (z5) {
                                mapL.put("confirmed", Boolean.TRUE);
                                w3.f(str9, ua.a(mapL));
                            }
                        } else {
                            str10 = str8;
                            z5 = z3;
                            map4 = mapH3;
                            map5 = map;
                            map6 = map3;
                            str11 = str7;
                            ref$ObjectRef2 = ref$ObjectRef;
                            syncMode3 = syncMode4;
                            str12 = strF;
                        }
                        if (z5) {
                            if (syncMode != syncMode3) {
                                return false;
                            }
                            w3.f(str9, str11);
                            xu.a("Local favorites changed during synchronization");
                            return false;
                        }
                    } else {
                        sk1Var = sk1VarA2;
                        if (!z4) {
                        }
                        if (strC == null) {
                            obj3 = "base";
                            strA = ua.a(nq1.f(zg3.a(obj3, "")));
                        } else {
                            obj3 = "base";
                            strA = strC;
                        }
                        Map map13 = mapH2;
                        strF = w62.f();
                        str7 = strA;
                        Pair pairA1111 = zg3.a(obj3, h01.i(mapH3));
                        Pair pairA1112 = zg3.a("id", strF);
                        Pair pairA1113 = zg3.a("original", h01.i(linkedHashMap));
                        Pair pairA1114 = zg3.a(obj, h(sk1VarA));
                        Pair pairA1115 = zg3.a("confirmed", Boolean.valueOf(!z4));
                        Pair[] pairArr7 = new Pair[5];
                        pairArr7[0] = pairA1111;
                        pairArr7[1] = pairA1112;
                        pairArr7[2] = pairA1113;
                        pairArr7[c] = pairA1114;
                        pairArr7[4] = pairA1115;
                        mapL = kotlin.collections.a.l(pairArr7);
                        mapL.put("observed", h01.i(map13));
                        if (z4) {
                            mapL.put(obj2, g(sk1VarA3));
                            w3.f(str2, h(sk1VarA));
                            if (syncMode == SyncMode.PUSH) {
                                if (!ai1.a(mapH3, map3)) {
                                }
                                e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                                return true;
                            }
                        }
                        sk1Var2 = sk1VarA;
                        str8 = str5;
                        str9 = str3;
                        syncMode2 = SyncMode.PUSH;
                        if (syncMode != syncMode2) {
                            mapL.put("push", Boolean.TRUE);
                        } else {
                            mapL.put("push", Boolean.TRUE);
                        }
                        w3.f(str9, ua.a(mapL));
                        if (z4) {
                            if (syncMode == syncMode2) {
                                io3Var2 = null;
                            } else {
                                io3Var2 = io3Var;
                            }
                            boolean z14 = z3;
                            syncMode3 = syncMode4;
                            io3 io3Var9 = io3Var2;
                            z5 = z14;
                            str10 = str8;
                            map4 = mapH3;
                            map6 = map3;
                            str12 = strF;
                            str11 = str7;
                            map5 = map;
                            ref$ObjectRef2 = ref$ObjectRef;
                            ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var9, (16 & 16) != 0);
                            if (z5) {
                                mapL.put("confirmed", Boolean.TRUE);
                                w3.f(str9, ua.a(mapL));
                            }
                        } else {
                            str10 = str8;
                            z5 = z3;
                            map4 = mapH3;
                            map5 = map;
                            map6 = map3;
                            str11 = str7;
                            ref$ObjectRef2 = ref$ObjectRef;
                            syncMode3 = syncMode4;
                            str12 = strF;
                        }
                        if (z5) {
                            if (syncMode != syncMode3) {
                                return false;
                            }
                            w3.f(str9, str11);
                            xu.a("Local favorites changed during synchronization");
                            return false;
                        }
                    }
                    if (str6 == null) {
                        if (ai1.a(str10, ref$ObjectRef2.element)) {
                            return true;
                        }
                    }
                    e(ref$ObjectRef2, str9, sk1Var2, z4, sk1Var, sk1VarA3);
                    return true;
                }
                c = 3;
                z3 = false;
                sk1VarA = kotlin.a.a(new w61() { // from class: b01
                    @Override // defpackage.w61
                    public final Object invoke() {
                        return d01.b(map3);
                    }
                });
                ref$ObjectRef = new Ref$ObjectRef();
                z4 = z2;
                ref$ObjectRef.element = io3Var.b();
                sk1VarA2 = kotlin.a.a(new w61() { // from class: c01
                    @Override // defpackage.w61
                    public final Object invoke() {
                        return d01.a(str2);
                    }
                });
                if (z4) {
                    sk1Var = sk1VarA2;
                    if (!z4) {
                    }
                    if (strC == null) {
                        obj3 = "base";
                        strA = ua.a(nq1.f(zg3.a(obj3, "")));
                    } else {
                        obj3 = "base";
                        strA = strC;
                    }
                    Map map14 = mapH2;
                    strF = w62.f();
                    str7 = strA;
                    Pair pairA1116 = zg3.a(obj3, h01.i(mapH3));
                    Pair pairA1117 = zg3.a("id", strF);
                    Pair pairA1118 = zg3.a("original", h01.i(linkedHashMap));
                    Pair pairA1119 = zg3.a(obj, h(sk1VarA));
                    Pair pairA11110 = zg3.a("confirmed", Boolean.valueOf(!z4));
                    Pair[] pairArr8 = new Pair[5];
                    pairArr8[0] = pairA1116;
                    pairArr8[1] = pairA1117;
                    pairArr8[2] = pairA1118;
                    pairArr8[c] = pairA1119;
                    pairArr8[4] = pairA11110;
                    mapL = kotlin.collections.a.l(pairArr8);
                    mapL.put("observed", h01.i(map14));
                    if (z4) {
                        mapL.put(obj2, g(sk1VarA3));
                        w3.f(str2, h(sk1VarA));
                        if (syncMode == SyncMode.PUSH) {
                            if (!ai1.a(mapH3, map3)) {
                            }
                            e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                            return true;
                        }
                    }
                    sk1Var2 = sk1VarA;
                    str8 = str5;
                    str9 = str3;
                    syncMode2 = SyncMode.PUSH;
                    if (syncMode != syncMode2) {
                        mapL.put("push", Boolean.TRUE);
                    } else {
                        mapL.put("push", Boolean.TRUE);
                    }
                    w3.f(str9, ua.a(mapL));
                    if (z4) {
                        if (syncMode == syncMode2) {
                            io3Var2 = null;
                        } else {
                            io3Var2 = io3Var;
                        }
                        boolean z15 = z3;
                        syncMode3 = syncMode4;
                        io3 io3Var10 = io3Var2;
                        z5 = z15;
                        str10 = str8;
                        map4 = mapH3;
                        map6 = map3;
                        str12 = strF;
                        str11 = str7;
                        map5 = map;
                        ref$ObjectRef2 = ref$ObjectRef;
                        ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var10, (16 & 16) != 0);
                        if (z5) {
                            mapL.put("confirmed", Boolean.TRUE);
                            w3.f(str9, ua.a(mapL));
                        }
                    } else {
                        str10 = str8;
                        z5 = z3;
                        map4 = mapH3;
                        map5 = map;
                        map6 = map3;
                        str11 = str7;
                        ref$ObjectRef2 = ref$ObjectRef;
                        syncMode3 = syncMode4;
                        str12 = strF;
                    }
                    if (z5) {
                        if (syncMode != syncMode3) {
                            return false;
                        }
                        w3.f(str9, str11);
                        xu.a("Local favorites changed during synchronization");
                        return false;
                    }
                } else {
                    sk1Var = sk1VarA2;
                    if (!z4) {
                    }
                    if (strC == null) {
                        obj3 = "base";
                        strA = ua.a(nq1.f(zg3.a(obj3, "")));
                    } else {
                        obj3 = "base";
                        strA = strC;
                    }
                    Map map15 = mapH2;
                    strF = w62.f();
                    str7 = strA;
                    Pair pairA11111 = zg3.a(obj3, h01.i(mapH3));
                    Pair pairA11112 = zg3.a("id", strF);
                    Pair pairA11113 = zg3.a("original", h01.i(linkedHashMap));
                    Pair pairA11114 = zg3.a(obj, h(sk1VarA));
                    Pair pairA11115 = zg3.a("confirmed", Boolean.valueOf(!z4));
                    Pair[] pairArr9 = new Pair[5];
                    pairArr9[0] = pairA11111;
                    pairArr9[1] = pairA11112;
                    pairArr9[2] = pairA11113;
                    pairArr9[c] = pairA11114;
                    pairArr9[4] = pairA11115;
                    mapL = kotlin.collections.a.l(pairArr9);
                    mapL.put("observed", h01.i(map15));
                    if (z4) {
                        mapL.put(obj2, g(sk1VarA3));
                        w3.f(str2, h(sk1VarA));
                        if (syncMode == SyncMode.PUSH) {
                            if (!ai1.a(mapH3, map3)) {
                            }
                            e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                            return true;
                        }
                    }
                    sk1Var2 = sk1VarA;
                    str8 = str5;
                    str9 = str3;
                    syncMode2 = SyncMode.PUSH;
                    if (syncMode != syncMode2) {
                        mapL.put("push", Boolean.TRUE);
                    } else {
                        mapL.put("push", Boolean.TRUE);
                    }
                    w3.f(str9, ua.a(mapL));
                    if (z4) {
                        if (syncMode == syncMode2) {
                            io3Var2 = null;
                        } else {
                            io3Var2 = io3Var;
                        }
                        boolean z16 = z3;
                        syncMode3 = syncMode4;
                        io3 io3Var11 = io3Var2;
                        z5 = z16;
                        str10 = str8;
                        map4 = mapH3;
                        map6 = map3;
                        str12 = strF;
                        str11 = str7;
                        map5 = map;
                        ref$ObjectRef2 = ref$ObjectRef;
                        ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var11, (16 & 16) != 0);
                        if (z5) {
                            mapL.put("confirmed", Boolean.TRUE);
                            w3.f(str9, ua.a(mapL));
                        }
                    } else {
                        str10 = str8;
                        z5 = z3;
                        map4 = mapH3;
                        map5 = map;
                        map6 = map3;
                        str11 = str7;
                        ref$ObjectRef2 = ref$ObjectRef;
                        syncMode3 = syncMode4;
                        str12 = strF;
                    }
                    if (z5) {
                        if (syncMode != syncMode3) {
                            return false;
                        }
                        w3.f(str9, str11);
                        xu.a("Local favorites changed during synchronization");
                        return false;
                    }
                }
                if (str6 == null) {
                    if (ai1.a(str10, ref$ObjectRef2.element)) {
                        return true;
                    }
                }
                e(ref$ObjectRef2, str9, sk1Var2, z4, sk1Var, sk1VarA3);
                return true;
            }
            c = 3;
            z3 = true;
            sk1VarA = kotlin.a.a(new w61() { // from class: b01
                @Override // defpackage.w61
                public final Object invoke() {
                    return d01.b(map3);
                }
            });
            ref$ObjectRef = new Ref$ObjectRef();
            z4 = z2;
            ref$ObjectRef.element = io3Var.b();
            sk1VarA2 = kotlin.a.a(new w61() { // from class: c01
                @Override // defpackage.w61
                public final Object invoke() {
                    return d01.a(str2);
                }
            });
            if (z4) {
                sk1Var = sk1VarA2;
                if (!z4) {
                }
                if (strC == null) {
                    obj3 = "base";
                    strA = ua.a(nq1.f(zg3.a(obj3, "")));
                } else {
                    obj3 = "base";
                    strA = strC;
                }
                Map map16 = mapH2;
                strF = w62.f();
                str7 = strA;
                Pair pairA11116 = zg3.a(obj3, h01.i(mapH3));
                Pair pairA11117 = zg3.a("id", strF);
                Pair pairA11118 = zg3.a("original", h01.i(linkedHashMap));
                Pair pairA11119 = zg3.a(obj, h(sk1VarA));
                Pair pairA111110 = zg3.a("confirmed", Boolean.valueOf(!z4));
                Pair[] pairArr10 = new Pair[5];
                pairArr10[0] = pairA11116;
                pairArr10[1] = pairA11117;
                pairArr10[2] = pairA11118;
                pairArr10[c] = pairA11119;
                pairArr10[4] = pairA111110;
                mapL = kotlin.collections.a.l(pairArr10);
                mapL.put("observed", h01.i(map16));
                if (z4) {
                    mapL.put(obj2, g(sk1VarA3));
                    w3.f(str2, h(sk1VarA));
                    if (syncMode == SyncMode.PUSH) {
                        if (!ai1.a(mapH3, map3)) {
                        }
                        e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                        return true;
                    }
                }
                sk1Var2 = sk1VarA;
                str8 = str5;
                str9 = str3;
                syncMode2 = SyncMode.PUSH;
                if (syncMode != syncMode2) {
                    mapL.put("push", Boolean.TRUE);
                } else {
                    mapL.put("push", Boolean.TRUE);
                }
                w3.f(str9, ua.a(mapL));
                if (z4) {
                    if (syncMode == syncMode2) {
                        io3Var2 = null;
                    } else {
                        io3Var2 = io3Var;
                    }
                    boolean z17 = z3;
                    syncMode3 = syncMode4;
                    io3 io3Var12 = io3Var2;
                    z5 = z17;
                    str10 = str8;
                    map4 = mapH3;
                    map6 = map3;
                    str12 = strF;
                    str11 = str7;
                    map5 = map;
                    ref$ObjectRef2 = ref$ObjectRef;
                    ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var12, (16 & 16) != 0);
                    if (z5) {
                        mapL.put("confirmed", Boolean.TRUE);
                        w3.f(str9, ua.a(mapL));
                    }
                } else {
                    str10 = str8;
                    z5 = z3;
                    map4 = mapH3;
                    map5 = map;
                    map6 = map3;
                    str11 = str7;
                    ref$ObjectRef2 = ref$ObjectRef;
                    syncMode3 = syncMode4;
                    str12 = strF;
                }
                if (z5) {
                    if (syncMode != syncMode3) {
                        return false;
                    }
                    w3.f(str9, str11);
                    xu.a("Local favorites changed during synchronization");
                    return false;
                }
            } else {
                sk1Var = sk1VarA2;
                if (!z4) {
                }
                if (strC == null) {
                    obj3 = "base";
                    strA = ua.a(nq1.f(zg3.a(obj3, "")));
                } else {
                    obj3 = "base";
                    strA = strC;
                }
                Map map17 = mapH2;
                strF = w62.f();
                str7 = strA;
                Pair pairA111111 = zg3.a(obj3, h01.i(mapH3));
                Pair pairA111112 = zg3.a("id", strF);
                Pair pairA111113 = zg3.a("original", h01.i(linkedHashMap));
                Pair pairA111114 = zg3.a(obj, h(sk1VarA));
                Pair pairA111115 = zg3.a("confirmed", Boolean.valueOf(!z4));
                Pair[] pairArr11 = new Pair[5];
                pairArr11[0] = pairA111111;
                pairArr11[1] = pairA111112;
                pairArr11[2] = pairA111113;
                pairArr11[c] = pairA111114;
                pairArr11[4] = pairA111115;
                mapL = kotlin.collections.a.l(pairArr11);
                mapL.put("observed", h01.i(map17));
                if (z4) {
                    mapL.put(obj2, g(sk1VarA3));
                    w3.f(str2, h(sk1VarA));
                    if (syncMode == SyncMode.PUSH) {
                        if (!ai1.a(mapH3, map3)) {
                        }
                        e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                        return true;
                    }
                }
                sk1Var2 = sk1VarA;
                str8 = str5;
                str9 = str3;
                syncMode2 = SyncMode.PUSH;
                if (syncMode != syncMode2) {
                    mapL.put("push", Boolean.TRUE);
                } else {
                    mapL.put("push", Boolean.TRUE);
                }
                w3.f(str9, ua.a(mapL));
                if (z4) {
                    if (syncMode == syncMode2) {
                        io3Var2 = null;
                    } else {
                        io3Var2 = io3Var;
                    }
                    boolean z18 = z3;
                    syncMode3 = syncMode4;
                    io3 io3Var13 = io3Var2;
                    z5 = z18;
                    str10 = str8;
                    map4 = mapH3;
                    map6 = map3;
                    str12 = strF;
                    str11 = str7;
                    map5 = map;
                    ref$ObjectRef2 = ref$ObjectRef;
                    ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var13, (16 & 16) != 0);
                    if (z5) {
                        mapL.put("confirmed", Boolean.TRUE);
                        w3.f(str9, ua.a(mapL));
                    }
                } else {
                    str10 = str8;
                    z5 = z3;
                    map4 = mapH3;
                    map5 = map;
                    map6 = map3;
                    str11 = str7;
                    ref$ObjectRef2 = ref$ObjectRef;
                    syncMode3 = syncMode4;
                    str12 = strF;
                }
                if (z5) {
                    if (syncMode != syncMode3) {
                        return false;
                    }
                    w3.f(str9, str11);
                    xu.a("Local favorites changed during synchronization");
                    return false;
                }
            }
            if (str6 == null) {
                if (ai1.a(str10, ref$ObjectRef2.element)) {
                    return true;
                }
            }
            e(ref$ObjectRef2, str9, sk1Var2, z4, sk1Var, sk1VarA3);
            return true;
        }
        io3Var = io3VarG;
        map2 = mapH;
        z = false;
        if (!io3Var.c()) {
            mapH2 = kotlin.collections.a.h();
        } else {
            mapH2 = kotlin.collections.a.h();
        }
        if (str13 == null) {
            obj = "target";
            str6 = str13;
            obj2 = "before";
            mapG = linkedHashMap;
            mapH3 = map2;
        } else {
            obj = "target";
            str6 = str13;
            obj2 = "before";
            mapG = linkedHashMap;
            mapH3 = map2;
        }
        i = a.a[syncMode.ordinal()];
        if (i == 1) {
            map3 = linkedHashMap;
        } else if (i == 2) {
            map3 = mapH2;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            if (io3Var.c()) {
                mapG = h01.g(mapH3, mapG, mapH2);
            }
            map3 = mapG;
        }
        if (syncMode != syncMode4) {
            z2 = false;
        } else {
            z2 = false;
        }
        if (ai1.a(linkedHashMap, map3)) {
            if (syncMode != SyncMode.PUSH) {
                c = 3;
                if (listJ.size() != linkedHashMap.size()) {
                }
                sk1VarA = kotlin.a.a(new w61() { // from class: b01
                    @Override // defpackage.w61
                    public final Object invoke() {
                        return d01.b(map3);
                    }
                });
                ref$ObjectRef = new Ref$ObjectRef();
                z4 = z2;
                ref$ObjectRef.element = io3Var.b();
                sk1VarA2 = kotlin.a.a(new w61() { // from class: c01
                    @Override // defpackage.w61
                    public final Object invoke() {
                        return d01.a(str2);
                    }
                });
                if (z4) {
                    sk1Var = sk1VarA2;
                    if (!z4) {
                    }
                    if (strC == null) {
                        obj3 = "base";
                        strA = ua.a(nq1.f(zg3.a(obj3, "")));
                    } else {
                        obj3 = "base";
                        strA = strC;
                    }
                    Map map18 = mapH2;
                    strF = w62.f();
                    str7 = strA;
                    Pair pairA111116 = zg3.a(obj3, h01.i(mapH3));
                    Pair pairA111117 = zg3.a("id", strF);
                    Pair pairA111118 = zg3.a("original", h01.i(linkedHashMap));
                    Pair pairA111119 = zg3.a(obj, h(sk1VarA));
                    Pair pairA1111110 = zg3.a("confirmed", Boolean.valueOf(!z4));
                    Pair[] pairArr12 = new Pair[5];
                    pairArr12[0] = pairA111116;
                    pairArr12[1] = pairA111117;
                    pairArr12[2] = pairA111118;
                    pairArr12[c] = pairA111119;
                    pairArr12[4] = pairA1111110;
                    mapL = kotlin.collections.a.l(pairArr12);
                    mapL.put("observed", h01.i(map18));
                    if (z4) {
                        mapL.put(obj2, g(sk1VarA3));
                        w3.f(str2, h(sk1VarA));
                        if (syncMode == SyncMode.PUSH) {
                            if (!ai1.a(mapH3, map3)) {
                            }
                            e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                            return true;
                        }
                    }
                    sk1Var2 = sk1VarA;
                    str8 = str5;
                    str9 = str3;
                    syncMode2 = SyncMode.PUSH;
                    if (syncMode != syncMode2) {
                        mapL.put("push", Boolean.TRUE);
                    } else {
                        mapL.put("push", Boolean.TRUE);
                    }
                    w3.f(str9, ua.a(mapL));
                    if (z4) {
                        if (syncMode == syncMode2) {
                            io3Var2 = null;
                        } else {
                            io3Var2 = io3Var;
                        }
                        boolean z19 = z3;
                        syncMode3 = syncMode4;
                        io3 io3Var14 = io3Var2;
                        z5 = z19;
                        str10 = str8;
                        map4 = mapH3;
                        map6 = map3;
                        str12 = strF;
                        str11 = str7;
                        map5 = map;
                        ref$ObjectRef2 = ref$ObjectRef;
                        ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var14, (16 & 16) != 0);
                        if (z5) {
                            mapL.put("confirmed", Boolean.TRUE);
                            w3.f(str9, ua.a(mapL));
                        }
                    } else {
                        str10 = str8;
                        z5 = z3;
                        map4 = mapH3;
                        map5 = map;
                        map6 = map3;
                        str11 = str7;
                        ref$ObjectRef2 = ref$ObjectRef;
                        syncMode3 = syncMode4;
                        str12 = strF;
                    }
                    if (z5) {
                        if (syncMode != syncMode3) {
                            return false;
                        }
                        w3.f(str9, str11);
                        xu.a("Local favorites changed during synchronization");
                        return false;
                    }
                } else {
                    sk1Var = sk1VarA2;
                    if (!z4) {
                    }
                    if (strC == null) {
                        obj3 = "base";
                        strA = ua.a(nq1.f(zg3.a(obj3, "")));
                    } else {
                        obj3 = "base";
                        strA = strC;
                    }
                    Map map19 = mapH2;
                    strF = w62.f();
                    str7 = strA;
                    Pair pairA1111111 = zg3.a(obj3, h01.i(mapH3));
                    Pair pairA1111112 = zg3.a("id", strF);
                    Pair pairA1111113 = zg3.a("original", h01.i(linkedHashMap));
                    Pair pairA1111114 = zg3.a(obj, h(sk1VarA));
                    Pair pairA1111115 = zg3.a("confirmed", Boolean.valueOf(!z4));
                    Pair[] pairArr13 = new Pair[5];
                    pairArr13[0] = pairA1111111;
                    pairArr13[1] = pairA1111112;
                    pairArr13[2] = pairA1111113;
                    pairArr13[c] = pairA1111114;
                    pairArr13[4] = pairA1111115;
                    mapL = kotlin.collections.a.l(pairArr13);
                    mapL.put("observed", h01.i(map19));
                    if (z4) {
                        mapL.put(obj2, g(sk1VarA3));
                        w3.f(str2, h(sk1VarA));
                        if (syncMode == SyncMode.PUSH) {
                            if (!ai1.a(mapH3, map3)) {
                            }
                            e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                            return true;
                        }
                    }
                    sk1Var2 = sk1VarA;
                    str8 = str5;
                    str9 = str3;
                    syncMode2 = SyncMode.PUSH;
                    if (syncMode != syncMode2) {
                        mapL.put("push", Boolean.TRUE);
                    } else {
                        mapL.put("push", Boolean.TRUE);
                    }
                    w3.f(str9, ua.a(mapL));
                    if (z4) {
                        if (syncMode == syncMode2) {
                            io3Var2 = null;
                        } else {
                            io3Var2 = io3Var;
                        }
                        boolean z110 = z3;
                        syncMode3 = syncMode4;
                        io3 io3Var15 = io3Var2;
                        z5 = z110;
                        str10 = str8;
                        map4 = mapH3;
                        map6 = map3;
                        str12 = strF;
                        str11 = str7;
                        map5 = map;
                        ref$ObjectRef2 = ref$ObjectRef;
                        ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var15, (16 & 16) != 0);
                        if (z5) {
                            mapL.put("confirmed", Boolean.TRUE);
                            w3.f(str9, ua.a(mapL));
                        }
                    } else {
                        str10 = str8;
                        z5 = z3;
                        map4 = mapH3;
                        map5 = map;
                        map6 = map3;
                        str11 = str7;
                        ref$ObjectRef2 = ref$ObjectRef;
                        syncMode3 = syncMode4;
                        str12 = strF;
                    }
                    if (z5) {
                        if (syncMode != syncMode3) {
                            return false;
                        }
                        w3.f(str9, str11);
                        xu.a("Local favorites changed during synchronization");
                        return false;
                    }
                }
                if (str6 == null) {
                    if (ai1.a(str10, ref$ObjectRef2.element)) {
                        return true;
                    }
                }
                e(ref$ObjectRef2, str9, sk1Var2, z4, sk1Var, sk1VarA3);
                return true;
            }
            c = 3;
            z3 = false;
            sk1VarA = kotlin.a.a(new w61() { // from class: b01
                @Override // defpackage.w61
                public final Object invoke() {
                    return d01.b(map3);
                }
            });
            ref$ObjectRef = new Ref$ObjectRef();
            z4 = z2;
            ref$ObjectRef.element = io3Var.b();
            sk1VarA2 = kotlin.a.a(new w61() { // from class: c01
                @Override // defpackage.w61
                public final Object invoke() {
                    return d01.a(str2);
                }
            });
            if (z4) {
                sk1Var = sk1VarA2;
                if (!z4) {
                }
                if (strC == null) {
                    obj3 = "base";
                    strA = ua.a(nq1.f(zg3.a(obj3, "")));
                } else {
                    obj3 = "base";
                    strA = strC;
                }
                Map map110 = mapH2;
                strF = w62.f();
                str7 = strA;
                Pair pairA1111116 = zg3.a(obj3, h01.i(mapH3));
                Pair pairA1111117 = zg3.a("id", strF);
                Pair pairA1111118 = zg3.a("original", h01.i(linkedHashMap));
                Pair pairA1111119 = zg3.a(obj, h(sk1VarA));
                Pair pairA11111110 = zg3.a("confirmed", Boolean.valueOf(!z4));
                Pair[] pairArr14 = new Pair[5];
                pairArr14[0] = pairA1111116;
                pairArr14[1] = pairA1111117;
                pairArr14[2] = pairA1111118;
                pairArr14[c] = pairA1111119;
                pairArr14[4] = pairA11111110;
                mapL = kotlin.collections.a.l(pairArr14);
                mapL.put("observed", h01.i(map110));
                if (z4) {
                    mapL.put(obj2, g(sk1VarA3));
                    w3.f(str2, h(sk1VarA));
                    if (syncMode == SyncMode.PUSH) {
                        if (!ai1.a(mapH3, map3)) {
                        }
                        e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                        return true;
                    }
                }
                sk1Var2 = sk1VarA;
                str8 = str5;
                str9 = str3;
                syncMode2 = SyncMode.PUSH;
                if (syncMode != syncMode2) {
                    mapL.put("push", Boolean.TRUE);
                } else {
                    mapL.put("push", Boolean.TRUE);
                }
                w3.f(str9, ua.a(mapL));
                if (z4) {
                    if (syncMode == syncMode2) {
                        io3Var2 = null;
                    } else {
                        io3Var2 = io3Var;
                    }
                    boolean z111 = z3;
                    syncMode3 = syncMode4;
                    io3 io3Var16 = io3Var2;
                    z5 = z111;
                    str10 = str8;
                    map4 = mapH3;
                    map6 = map3;
                    str12 = strF;
                    str11 = str7;
                    map5 = map;
                    ref$ObjectRef2 = ref$ObjectRef;
                    ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var16, (16 & 16) != 0);
                    if (z5) {
                        mapL.put("confirmed", Boolean.TRUE);
                        w3.f(str9, ua.a(mapL));
                    }
                } else {
                    str10 = str8;
                    z5 = z3;
                    map4 = mapH3;
                    map5 = map;
                    map6 = map3;
                    str11 = str7;
                    ref$ObjectRef2 = ref$ObjectRef;
                    syncMode3 = syncMode4;
                    str12 = strF;
                }
                if (z5) {
                    if (syncMode != syncMode3) {
                        return false;
                    }
                    w3.f(str9, str11);
                    xu.a("Local favorites changed during synchronization");
                    return false;
                }
            } else {
                sk1Var = sk1VarA2;
                if (!z4) {
                }
                if (strC == null) {
                    obj3 = "base";
                    strA = ua.a(nq1.f(zg3.a(obj3, "")));
                } else {
                    obj3 = "base";
                    strA = strC;
                }
                Map map111 = mapH2;
                strF = w62.f();
                str7 = strA;
                Pair pairA11111111 = zg3.a(obj3, h01.i(mapH3));
                Pair pairA11111112 = zg3.a("id", strF);
                Pair pairA11111113 = zg3.a("original", h01.i(linkedHashMap));
                Pair pairA11111114 = zg3.a(obj, h(sk1VarA));
                Pair pairA11111115 = zg3.a("confirmed", Boolean.valueOf(!z4));
                Pair[] pairArr15 = new Pair[5];
                pairArr15[0] = pairA11111111;
                pairArr15[1] = pairA11111112;
                pairArr15[2] = pairA11111113;
                pairArr15[c] = pairA11111114;
                pairArr15[4] = pairA11111115;
                mapL = kotlin.collections.a.l(pairArr15);
                mapL.put("observed", h01.i(map111));
                if (z4) {
                    mapL.put(obj2, g(sk1VarA3));
                    w3.f(str2, h(sk1VarA));
                    if (syncMode == SyncMode.PUSH) {
                        if (!ai1.a(mapH3, map3)) {
                        }
                        e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                        return true;
                    }
                }
                sk1Var2 = sk1VarA;
                str8 = str5;
                str9 = str3;
                syncMode2 = SyncMode.PUSH;
                if (syncMode != syncMode2) {
                    mapL.put("push", Boolean.TRUE);
                } else {
                    mapL.put("push", Boolean.TRUE);
                }
                w3.f(str9, ua.a(mapL));
                if (z4) {
                    if (syncMode == syncMode2) {
                        io3Var2 = null;
                    } else {
                        io3Var2 = io3Var;
                    }
                    boolean z112 = z3;
                    syncMode3 = syncMode4;
                    io3 io3Var17 = io3Var2;
                    z5 = z112;
                    str10 = str8;
                    map4 = mapH3;
                    map6 = map3;
                    str12 = strF;
                    str11 = str7;
                    map5 = map;
                    ref$ObjectRef2 = ref$ObjectRef;
                    ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var17, (16 & 16) != 0);
                    if (z5) {
                        mapL.put("confirmed", Boolean.TRUE);
                        w3.f(str9, ua.a(mapL));
                    }
                } else {
                    str10 = str8;
                    z5 = z3;
                    map4 = mapH3;
                    map5 = map;
                    map6 = map3;
                    str11 = str7;
                    ref$ObjectRef2 = ref$ObjectRef;
                    syncMode3 = syncMode4;
                    str12 = strF;
                }
                if (z5) {
                    if (syncMode != syncMode3) {
                        return false;
                    }
                    w3.f(str9, str11);
                    xu.a("Local favorites changed during synchronization");
                    return false;
                }
            }
            if (str6 == null) {
                if (ai1.a(str10, ref$ObjectRef2.element)) {
                    return true;
                }
            }
            e(ref$ObjectRef2, str9, sk1Var2, z4, sk1Var, sk1VarA3);
            return true;
        }
        c = 3;
        z3 = true;
        sk1VarA = kotlin.a.a(new w61() { // from class: b01
            @Override // defpackage.w61
            public final Object invoke() {
                return d01.b(map3);
            }
        });
        ref$ObjectRef = new Ref$ObjectRef();
        z4 = z2;
        ref$ObjectRef.element = io3Var.b();
        sk1VarA2 = kotlin.a.a(new w61() { // from class: c01
            @Override // defpackage.w61
            public final Object invoke() {
                return d01.a(str2);
            }
        });
        if (z4) {
            sk1Var = sk1VarA2;
            if (!z4) {
            }
            if (strC == null) {
                obj3 = "base";
                strA = ua.a(nq1.f(zg3.a(obj3, "")));
            } else {
                obj3 = "base";
                strA = strC;
            }
            Map map112 = mapH2;
            strF = w62.f();
            str7 = strA;
            Pair pairA11111116 = zg3.a(obj3, h01.i(mapH3));
            Pair pairA11111117 = zg3.a("id", strF);
            Pair pairA11111118 = zg3.a("original", h01.i(linkedHashMap));
            Pair pairA11111119 = zg3.a(obj, h(sk1VarA));
            Pair pairA111111110 = zg3.a("confirmed", Boolean.valueOf(!z4));
            Pair[] pairArr16 = new Pair[5];
            pairArr16[0] = pairA11111116;
            pairArr16[1] = pairA11111117;
            pairArr16[2] = pairA11111118;
            pairArr16[c] = pairA11111119;
            pairArr16[4] = pairA111111110;
            mapL = kotlin.collections.a.l(pairArr16);
            mapL.put("observed", h01.i(map112));
            if (z4) {
                mapL.put(obj2, g(sk1VarA3));
                w3.f(str2, h(sk1VarA));
                if (syncMode == SyncMode.PUSH) {
                    if (!ai1.a(mapH3, map3)) {
                    }
                    e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                    return true;
                }
            }
            sk1Var2 = sk1VarA;
            str8 = str5;
            str9 = str3;
            syncMode2 = SyncMode.PUSH;
            if (syncMode != syncMode2) {
                mapL.put("push", Boolean.TRUE);
            } else {
                mapL.put("push", Boolean.TRUE);
            }
            w3.f(str9, ua.a(mapL));
            if (z4) {
                if (syncMode == syncMode2) {
                    io3Var2 = null;
                } else {
                    io3Var2 = io3Var;
                }
                boolean z113 = z3;
                syncMode3 = syncMode4;
                io3 io3Var18 = io3Var2;
                z5 = z113;
                str10 = str8;
                map4 = mapH3;
                map6 = map3;
                str12 = strF;
                str11 = str7;
                map5 = map;
                ref$ObjectRef2 = ref$ObjectRef;
                ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var18, (16 & 16) != 0);
                if (z5) {
                    mapL.put("confirmed", Boolean.TRUE);
                    w3.f(str9, ua.a(mapL));
                }
            } else {
                str10 = str8;
                z5 = z3;
                map4 = mapH3;
                map5 = map;
                map6 = map3;
                str11 = str7;
                ref$ObjectRef2 = ref$ObjectRef;
                syncMode3 = syncMode4;
                str12 = strF;
            }
            if (z5) {
                if (syncMode != syncMode3) {
                    return false;
                }
                w3.f(str9, str11);
                xu.a("Local favorites changed during synchronization");
                return false;
            }
        } else {
            sk1Var = sk1VarA2;
            if (!z4) {
            }
            if (strC == null) {
                obj3 = "base";
                strA = ua.a(nq1.f(zg3.a(obj3, "")));
            } else {
                obj3 = "base";
                strA = strC;
            }
            Map map113 = mapH2;
            strF = w62.f();
            str7 = strA;
            Pair pairA111111111 = zg3.a(obj3, h01.i(mapH3));
            Pair pairA111111112 = zg3.a("id", strF);
            Pair pairA111111113 = zg3.a("original", h01.i(linkedHashMap));
            Pair pairA111111114 = zg3.a(obj, h(sk1VarA));
            Pair pairA111111115 = zg3.a("confirmed", Boolean.valueOf(!z4));
            Pair[] pairArr17 = new Pair[5];
            pairArr17[0] = pairA111111111;
            pairArr17[1] = pairA111111112;
            pairArr17[2] = pairA111111113;
            pairArr17[c] = pairA111111114;
            pairArr17[4] = pairA111111115;
            mapL = kotlin.collections.a.l(pairArr17);
            mapL.put("observed", h01.i(map113));
            if (z4) {
                mapL.put(obj2, g(sk1VarA3));
                w3.f(str2, h(sk1VarA));
                if (syncMode == SyncMode.PUSH) {
                    if (!ai1.a(mapH3, map3)) {
                    }
                    e(ref$ObjectRef, str3, sk1VarA, z4, sk1Var, sk1VarA3);
                    return true;
                }
            }
            sk1Var2 = sk1VarA;
            str8 = str5;
            str9 = str3;
            syncMode2 = SyncMode.PUSH;
            if (syncMode != syncMode2) {
                mapL.put("push", Boolean.TRUE);
            } else {
                mapL.put("push", Boolean.TRUE);
            }
            w3.f(str9, ua.a(mapL));
            if (z4) {
                if (syncMode == syncMode2) {
                    io3Var2 = null;
                } else {
                    io3Var2 = io3Var;
                }
                boolean z114 = z3;
                syncMode3 = syncMode4;
                io3 io3Var19 = io3Var2;
                z5 = z114;
                str10 = str8;
                map4 = mapH3;
                map6 = map3;
                str12 = strF;
                str11 = str7;
                map5 = map;
                ref$ObjectRef2 = ref$ObjectRef;
                ref$ObjectRef2.element = yn3Var.m(str, str2, "text/plain", io3Var19, (16 & 16) != 0);
                if (z5) {
                    mapL.put("confirmed", Boolean.TRUE);
                    w3.f(str9, ua.a(mapL));
                }
            } else {
                str10 = str8;
                z5 = z3;
                map4 = mapH3;
                map5 = map;
                map6 = map3;
                str11 = str7;
                ref$ObjectRef2 = ref$ObjectRef;
                syncMode3 = syncMode4;
                str12 = strF;
            }
            if (z5) {
                if (syncMode != syncMode3) {
                    return false;
                }
                w3.f(str9, str11);
                xu.a("Local favorites changed during synchronization");
                return false;
            }
        }
        if (str6 == null) {
            if (ai1.a(str10, ref$ObjectRef2.element)) {
                return true;
            }
        }
        e(ref$ObjectRef2, str9, sk1Var2, z4, sk1Var, sk1VarA3);
        return true;
    }

    public final void i(yn3 yn3Var, String str, String str2, String str3, i01 i01Var, SyncMode syncMode) {
        yn3Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        i01Var.getClass();
        syncMode.getClass();
        int i = 0;
        while (i < 3) {
            yn3 yn3Var2 = yn3Var;
            String str4 = str;
            String str5 = str2;
            String str6 = str3;
            i01 i01Var2 = i01Var;
            SyncMode syncMode2 = syncMode;
            if (a.d(yn3Var2, str4, str5, str6, i01Var2, syncMode2)) {
                return;
            }
            i++;
            yn3Var = yn3Var2;
            str = str4;
            str2 = str5;
            str3 = str6;
            i01Var = i01Var2;
            syncMode = syncMode2;
        }
        xu.a("Favorites changed during synchronization. Try again.");
    }
}
