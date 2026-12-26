package defpackage;

import com.tuyafeng.wormhole.SettingsSyncKt;
import com.tuyafeng.wormhole.SyncMode;
import com.tuyafeng.wormhole.WebDavException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class hx2 {
    public static final hx2 a = new hx2();

    public static String a(Map map) {
        return SettingsSyncKt.t(map);
    }

    public static final String c(ix2 ix2Var, String str) {
        ix2Var.d(str);
        String strC = w3.c(str);
        if (strC != null) {
            return strC;
        }
        xu.a("Required value was null.");
        return null;
    }

    public static final String d(sk1 sk1Var) {
        return (String) sk1Var.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0138  */
    /* JADX WARN: Code duplicated, block: B:101:0x013f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0148  */
    /* JADX WARN: Code duplicated, block: B:108:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0150  */
    /* JADX WARN: Code duplicated, block: B:112:0x015e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x0178  */
    /* JADX WARN: Code duplicated, block: B:122:0x0181  */
    /* JADX WARN: Code duplicated, block: B:123:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0191  */
    /* JADX WARN: Code duplicated, block: B:125:0x019c  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:133:0x01b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:135:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:142:0x01de  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:145:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:147:0x0200  */
    /* JADX WARN: Code duplicated, block: B:150:0x0208 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:158:0x021b  */
    /* JADX WARN: Code duplicated, block: B:161:0x022b  */
    /* JADX WARN: Code duplicated, block: B:163:0x024d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0255  */
    /* JADX WARN: Code duplicated, block: B:167:0x0259  */
    /* JADX WARN: Code duplicated, block: B:171:0x0274 A[Catch: WebDavException -> 0x027e, TRY_LEAVE, TryCatch #1 {WebDavException -> 0x027e, blocks: (B:169:0x026e, B:171:0x0274), top: B:266:0x026e }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0287  */
    /* JADX WARN: Code duplicated, block: B:181:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:195:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:197:0x030a  */
    /* JADX WARN: Code duplicated, block: B:199:0x0314  */
    /* JADX WARN: Code duplicated, block: B:201:0x0320  */
    /* JADX WARN: Code duplicated, block: B:209:0x033c  */
    /* JADX WARN: Code duplicated, block: B:212:0x0343  */
    /* JADX WARN: Code duplicated, block: B:215:0x034d  */
    /* JADX WARN: Code duplicated, block: B:220:0x0370  */
    /* JADX WARN: Code duplicated, block: B:228:0x03af  */
    /* JADX WARN: Code duplicated, block: B:232:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:246:0x040f  */
    /* JADX WARN: Code duplicated, block: B:249:0x041d  */
    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    /* JADX WARN: Code duplicated, block: B:259:0x0457  */
    /* JADX WARN: Code duplicated, block: B:272:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x0415 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x0330 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x0332 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x032a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x0324 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x03c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x03fe A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x0397 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x035d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:? A[LOOP:2: B:213:0x0347->B:294:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x0386 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:84:0x010a  */
    /* JADX WARN: Code duplicated, block: B:91:0x011f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0128  */
    public final void b(yn3 yn3Var, String str, String str2, String str3, ix2 ix2Var, SyncMode syncMode) {
        String str4;
        Map mapE;
        String str5;
        String str6;
        SyncMode syncMode2;
        String str7;
        boolean z;
        int i;
        io3 io3VarG;
        Object obj;
        io3 io3Var;
        String str8;
        Object obj2;
        Object obj3;
        String str9;
        Object obj4;
        boolean z2;
        Map mapH;
        String strC;
        SyncMode syncMode3;
        Map mapS;
        String strB;
        Map map;
        String str10;
        Object obj5;
        boolean z3;
        Map map2;
        String strF0;
        Map mapH2;
        Map map3;
        Map mapS2;
        boolean z4;
        Object obj6;
        final Map mapG;
        boolean z5;
        sk1 sk1VarA;
        Map map4;
        int i2;
        SyncMode syncMode4;
        Object obj7;
        Map map5;
        boolean z6;
        Object obj8;
        Object obj9;
        Object obj10;
        int i3;
        char c;
        String str11;
        SyncMode syncMode5;
        Map map6;
        String str12;
        String str13;
        Map map7;
        Map map8;
        Map mapS3;
        Map mapL;
        String strC2;
        Set setKeySet;
        Iterator it;
        LinkedHashMap linkedHashMap;
        String strT;
        String strC3;
        Map map9;
        Map mapL2;
        Object obj11;
        Object obj12;
        io3 io3Var2;
        Object obj13;
        ix2 ix2Var2 = ix2Var;
        SyncMode syncMode6 = syncMode;
        yn3Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        ix2Var2.getClass();
        syncMode6.getClass();
        boolean z7 = false;
        int i4 = 0;
        while (true) {
            if (i4 >= 3) {
                xu.a("Local settings changed during synchronization");
                return;
            }
            String strC4 = w3.c(str3);
            if (strC4 != null) {
                if (strC4.length() == 0) {
                    strC4 = null;
                }
                str4 = strC4;
            } else {
                str4 = null;
            }
            if (str4 == null) {
                mapE = null;
            } else {
                String str14 = s53.G(str4, "{", z7, 2, null) ? str4 : null;
                if (str14 != null) {
                    mapE = ua.e(str14);
                    if (mapE == null) {
                        py1.a("Required value was null.");
                        return;
                    }
                } else {
                    mapE = null;
                }
            }
            Object obj14 = mapE != null ? mapE.get("target") : null;
            String str15 = obj14 instanceof String ? (String) obj14 : null;
            Map mapS4 = str15 != null ? SettingsSyncKt.s(str15) : null;
            Object obj15 = mapE != null ? mapE.get("remote") : null;
            String str16 = obj15 instanceof String ? (String) obj15 : null;
            Object obj16 = mapE != null ? mapE.get("local") : null;
            String str17 = obj16 instanceof String ? (String) obj16 : null;
            if (mapS4 == null && str16 != null) {
                Object obj17 = mapE.get("etag");
                str5 = "Required value was null.";
                str6 = obj17 instanceof String ? (String) obj17 : null;
                syncMode2 = SyncMode.PULL;
                str7 = str4;
                if (syncMode6 != syncMode2) {
                    z = true;
                } else {
                    z = false;
                }
                i = i4;
                io3VarG = yn3Var.g(str, str2, z, str6);
                if (mapE == null) {
                    io3Var = io3VarG;
                    str8 = str7;
                } else {
                    obj = mapE.get("legacy");
                    io3Var = io3VarG;
                    if (obj instanceof String) {
                        str8 = (String) obj;
                    } else {
                        str8 = null;
                    }
                }
                if (str8 == null && io3Var.c()) {
                    obj2 = "target";
                    obj3 = "remote";
                    str9 = str16;
                    obj4 = "local";
                    z2 = ai1.a(w3.d(str2), w53.K0(str8, '\n', null, 2, null));
                    if (io3Var.c() || io3Var.f()) {
                        mapH = null;
                    } else {
                        String strC5 = w3.c(str2);
                        if (strC5 == null) {
                            xu.a(str5);
                            return;
                        }
                        mapH = SettingsSyncKt.s(strC5);
                    }
                    strC = c(ix2Var2, str2);
                    syncMode3 = SyncMode.SYNC;
                    if (syncMode6 != syncMode3 && io3Var.f() && ai1.a(strC, str17)) {
                        return;
                    }
                    if (str9 != null) {
                        mapS = SettingsSyncKt.s(str9);
                    } else {
                        mapS = null;
                    }
                    if (io3Var.f()) {
                        if (mapS == null) {
                            xu.a(str5);
                            return;
                        }
                        mapH = mapS;
                    } else if (mapH == null) {
                        mapH = a.h();
                    }
                    strB = io3Var.b();
                    map = mapS;
                    if (syncMode6 != syncMode3 && mapS4 != null) {
                        str10 = str17;
                        obj5 = "confirmed";
                        z3 = ai1.a(mapE.get("confirmed"), Boolean.TRUE) || ai1.a(mapS4, mapH);
                        if (z3) {
                            Object obj18 = mapE.get("original");
                            obj18.getClass();
                            strF0 = (String) obj18;
                            map2 = null;
                        } else if (str8 != null) {
                            map2 = null;
                            strF0 = w53.F0(str8, '\n', null, 2, null);
                        } else {
                            map2 = null;
                            strF0 = str10;
                        }
                        if (strF0 != null) {
                            mapH2 = SettingsSyncKt.s(strF0);
                        } else {
                            mapH2 = map2;
                        }
                        if (mapH2 == null) {
                            mapH2 = a.h();
                        }
                        if (z3 != 0) {
                            map3 = mapS4;
                            mapH = map3;
                        } else if (z2) {
                            map3 = mapS4;
                        } else {
                            map3 = mapS4;
                            mapH = map;
                        }
                        mapS2 = SettingsSyncKt.s(strC);
                        if (syncMode6 == syncMode2) {
                            if (io3Var.c()) {
                                syncMode3 = syncMode3;
                                if (syncMode6 == SyncMode.PUSH) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                Object obj19 = obj2;
                                str6 = str6;
                                obj6 = obj19;
                                strC = strC;
                                obj3 = obj3;
                                obj4 = obj4;
                                mapH2 = mapH2;
                                ix2Var2 = ix2Var;
                                mapG = SettingsSyncKt.g(ix2Var2, mapH, mapS2, mapH2, mapH, z4);
                            } else {
                                obj6 = obj2;
                                mapG = mapS2;
                            }
                            if (syncMode6 != syncMode2 || (syncMode6 == syncMode3 && io3Var.c() && (z3 || !ai1.a(mapH, mapH)))) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            sk1VarA = kotlin.a.a(new w61() { // from class: gx2
                                @Override // defpackage.w61
                                public final Object invoke() {
                                    return hx2.a(mapG);
                                }
                            });
                            if (ai1.a(mapG, mapH)) {
                                map4 = mapH2;
                                i2 = i;
                                syncMode4 = syncMode3;
                                obj7 = mapH;
                                map5 = mapS2;
                                z6 = z5;
                                obj8 = "etag";
                                obj9 = obj4;
                                obj10 = obj3;
                                i3 = 2;
                                c = 0;
                                str11 = str3;
                                syncMode5 = syncMode6;
                                map6 = mapG;
                                str12 = strC;
                            } else {
                                w3.f(str2, d(sk1VarA));
                                mapL2 = a.l(zg3.a("original", strC), zg3.a(obj6, d(sk1VarA)));
                                try {
                                    try {
                                        if (str8 != null) {
                                            mapL2.put("legacy", str8);
                                            obj11 = obj4;
                                        } else {
                                            obj11 = obj4;
                                            if (str9 != null) {
                                                mapL2.put(obj11, strF0);
                                                obj12 = obj3;
                                                mapL2.put(obj12, str9);
                                            }
                                            w3.f(str3, ua.a(mapL2));
                                            Object obj20 = obj11;
                                            if (syncMode6 == SyncMode.PUSH || io3Var.a()) {
                                                io3Var2 = io3Var;
                                            } else {
                                                io3Var2 = null;
                                            }
                                            map4 = mapH2;
                                            i2 = i;
                                            obj10 = obj12;
                                            syncMode4 = syncMode3;
                                            obj7 = mapH;
                                            map5 = mapS2;
                                            z6 = z5;
                                            obj8 = "etag";
                                            obj9 = obj20;
                                            obj13 = obj5;
                                            i3 = 2;
                                            c = 0;
                                            str11 = str3;
                                            syncMode5 = syncMode6;
                                            map6 = mapG;
                                            str12 = strC;
                                            strB = yn3Var.m(str, str2, "text/plain", io3Var2, (16 & 16) != 0);
                                            if (z6) {
                                                w3.f(str11, ua.a(a.n(mapL2, zg3.a(obj13, Boolean.TRUE))));
                                            }
                                        }
                                        strB = yn3Var.m(str, str2, "text/plain", io3Var2, (16 & 16) != 0);
                                        if (z6) {
                                            w3.f(str11, ua.a(a.n(mapL2, zg3.a(obj13, Boolean.TRUE))));
                                        }
                                    } catch (WebDavException e) {
                                        e = e;
                                        if (e.getStatus() != 412) {
                                            throw e;
                                        }
                                        w3.f(str11, str7 == null ? "" : str7);
                                        if (syncMode5 != SyncMode.SYNC || i2 == i3) {
                                            throw e;
                                        }
                                    }
                                    if (syncMode6 == SyncMode.PUSH) {
                                        io3Var2 = io3Var;
                                    } else {
                                        io3Var2 = io3Var;
                                    }
                                    map4 = mapH2;
                                    i2 = i;
                                    obj10 = obj12;
                                    syncMode4 = syncMode3;
                                    obj7 = mapH;
                                    map5 = mapS2;
                                    z6 = z5;
                                    obj8 = "etag";
                                    obj9 = obj20;
                                    obj13 = obj5;
                                    i3 = 2;
                                    c = 0;
                                    str11 = str3;
                                    syncMode5 = syncMode6;
                                    map6 = mapG;
                                    str12 = strC;
                                } catch (WebDavException e2) {
                                    e = e2;
                                    syncMode5 = syncMode6;
                                    str11 = str3;
                                    i2 = i;
                                    i3 = 2;
                                }
                                obj12 = obj3;
                                w3.f(str3, ua.a(mapL2));
                                Object obj21 = obj11;
                            }
                            str13 = strB;
                            if (z6) {
                                strC2 = c(ix2Var2, str2);
                                if (ai1.a(strC2, str12)) {
                                    mapS3 = map5;
                                } else {
                                    mapS3 = map5;
                                    if (!ai1.a(SettingsSyncKt.s(strC2), mapS3)) {
                                        if (syncMode5 == syncMode4) {
                                            xu.a("Local settings changed during download");
                                            return;
                                        } else {
                                            i4 = i2 + 1;
                                            syncMode6 = syncMode5;
                                            z7 = false;
                                        }
                                    }
                                }
                                setKeySet = map6.keySet();
                                if (!vy1.a(setKeySet) && setKeySet.isEmpty()) {
                                    strT = d(sk1VarA);
                                    break;
                                }
                                it = setKeySet.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        strT = d(sk1VarA);
                                        break;
                                    }
                                    if (((gk1) it.next()).b().length() == 0) {
                                        linkedHashMap = new LinkedHashMap();
                                        for (Map.Entry entry : map6.entrySet()) {
                                            if (((gk1) entry.getKey()).b().length() > 0) {
                                                linkedHashMap.put(entry.getKey(), entry.getValue());
                                            }
                                        }
                                        strT = SettingsSyncKt.t(linkedHashMap);
                                        break;
                                    }
                                }
                                w3.f(str2, strT);
                                ix2Var2.b(str2);
                                for (gk1 gk1Var : mapS3.keySet()) {
                                    if (SettingsSyncKt.a.contains(gk1Var.b())) {
                                        map9 = map6;
                                        if (map9.containsKey(gk1Var) && syncMode5 == SyncMode.SYNC) {
                                            if ((map == null ? a.h() : map).containsKey(gk1Var)) {
                                                Map map10 = map4;
                                                if (ai1.a(mapS3.get(gk1Var), map10.get(gk1Var))) {
                                                    ix2Var2.c(gk1Var.b(), gk1Var.a());
                                                }
                                                map6 = map9;
                                                map4 = map10;
                                            }
                                        }
                                        map6 = map9;
                                    }
                                }
                                map7 = map4;
                                map8 = map6;
                                strC3 = c(ix2Var2, str2);
                                if (!ai1.a(strC3, str12)) {
                                    mapS3 = SettingsSyncKt.s(strC3);
                                    str12 = strC3;
                                }
                            } else {
                                map7 = map4;
                                map8 = map6;
                                mapS3 = map5;
                            }
                            if (map3 != null && ai1.a(map, map8) && ai1.a(map7, mapS3) && ai1.a(map8, obj7) && ai1.a(str6, str13)) {
                                return;
                            }
                            Pair pairA = zg3.a(obj9, str12);
                            Pair pairA2 = zg3.a(obj10, d(sk1VarA));
                            Pair[] pairArr = new Pair[i3];
                            pairArr[c] = pairA;
                            pairArr[1] = pairA2;
                            mapL = a.l(pairArr);
                            if (str13 != null) {
                                mapL.put(obj8, str13);
                            }
                            w3.f(str11, ua.a(mapL));
                            return;
                        }
                        obj6 = obj2;
                        mapG = mapH;
                        ix2Var2 = ix2Var;
                        if (syncMode6 != syncMode2) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        sk1VarA = kotlin.a.a(new w61() { // from class: gx2
                            @Override // defpackage.w61
                            public final Object invoke() {
                                return hx2.a(mapG);
                            }
                        });
                        if (ai1.a(mapG, mapH)) {
                            w3.f(str2, d(sk1VarA));
                            mapL2 = a.l(zg3.a("original", strC), zg3.a(obj6, d(sk1VarA)));
                            if (str8 != null) {
                                mapL2.put("legacy", str8);
                                obj11 = obj4;
                            } else {
                                obj11 = obj4;
                                if (str9 != null) {
                                    mapL2.put(obj11, strF0);
                                    obj12 = obj3;
                                    mapL2.put(obj12, str9);
                                }
                                w3.f(str3, ua.a(mapL2));
                                Object obj22 = obj11;
                                if (syncMode6 == SyncMode.PUSH) {
                                    io3Var2 = io3Var;
                                } else {
                                    io3Var2 = io3Var;
                                }
                                map4 = mapH2;
                                i2 = i;
                                obj10 = obj12;
                                syncMode4 = syncMode3;
                                obj7 = mapH;
                                map5 = mapS2;
                                z6 = z5;
                                obj8 = "etag";
                                obj9 = obj22;
                                obj13 = obj5;
                                i3 = 2;
                                c = 0;
                                str11 = str3;
                                syncMode5 = syncMode6;
                                map6 = mapG;
                                str12 = strC;
                                strB = yn3Var.m(str, str2, "text/plain", io3Var2, (16 & 16) != 0);
                                if (z6) {
                                    w3.f(str11, ua.a(a.n(mapL2, zg3.a(obj13, Boolean.TRUE))));
                                }
                            }
                            obj12 = obj3;
                            w3.f(str3, ua.a(mapL2));
                            Object obj23 = obj11;
                            if (syncMode6 == SyncMode.PUSH) {
                                io3Var2 = io3Var;
                            } else {
                                io3Var2 = io3Var;
                            }
                            map4 = mapH2;
                            i2 = i;
                            obj10 = obj12;
                            syncMode4 = syncMode3;
                            obj7 = mapH;
                            map5 = mapS2;
                            z6 = z5;
                            obj8 = "etag";
                            obj9 = obj23;
                            obj13 = obj5;
                            i3 = 2;
                            c = 0;
                            str11 = str3;
                            syncMode5 = syncMode6;
                            map6 = mapG;
                            str12 = strC;
                            strB = yn3Var.m(str, str2, "text/plain", io3Var2, (16 & 16) != 0);
                            if (z6) {
                                w3.f(str11, ua.a(a.n(mapL2, zg3.a(obj13, Boolean.TRUE))));
                            }
                        } else {
                            map4 = mapH2;
                            i2 = i;
                            syncMode4 = syncMode3;
                            obj7 = mapH;
                            map5 = mapS2;
                            z6 = z5;
                            obj8 = "etag";
                            obj9 = obj4;
                            obj10 = obj3;
                            i3 = 2;
                            c = 0;
                            str11 = str3;
                            syncMode5 = syncMode6;
                            map6 = mapG;
                            str12 = strC;
                        }
                        str13 = strB;
                        if (z6) {
                            strC2 = c(ix2Var2, str2);
                            if (ai1.a(strC2, str12)) {
                                mapS3 = map5;
                                if (!ai1.a(SettingsSyncKt.s(strC2), mapS3)) {
                                    if (syncMode5 == syncMode4) {
                                        xu.a("Local settings changed during download");
                                        return;
                                    } else {
                                        i4 = i2 + 1;
                                        syncMode6 = syncMode5;
                                        z7 = false;
                                    }
                                }
                            } else {
                                mapS3 = map5;
                            }
                            setKeySet = map6.keySet();
                            if (!vy1.a(setKeySet)) {
                                it = setKeySet.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        strT = d(sk1VarA);
                                        break;
                                    }
                                    if (((gk1) it.next()).b().length() == 0) {
                                        linkedHashMap = new LinkedHashMap();
                                        while (r4.hasNext()) {
                                            if (((gk1) entry.getKey()).b().length() > 0) {
                                                linkedHashMap.put(entry.getKey(), entry.getValue());
                                            }
                                        }
                                        strT = SettingsSyncKt.t(linkedHashMap);
                                        break;
                                    }
                                }
                            } else {
                                it = setKeySet.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        strT = d(sk1VarA);
                                        break;
                                    }
                                    if (((gk1) it.next()).b().length() == 0) {
                                        linkedHashMap = new LinkedHashMap();
                                        while (r4.hasNext()) {
                                            if (((gk1) entry.getKey()).b().length() > 0) {
                                                linkedHashMap.put(entry.getKey(), entry.getValue());
                                            }
                                        }
                                        strT = SettingsSyncKt.t(linkedHashMap);
                                        break;
                                    }
                                }
                            }
                            w3.f(str2, strT);
                            ix2Var2.b(str2);
                            while (r1.hasNext()) {
                                if (SettingsSyncKt.a.contains(gk1Var.b())) {
                                    map9 = map6;
                                    if (map9.containsKey(gk1Var)) {
                                    }
                                    map6 = map9;
                                }
                            }
                            map7 = map4;
                            map8 = map6;
                            strC3 = c(ix2Var2, str2);
                            if (!ai1.a(strC3, str12)) {
                                mapS3 = SettingsSyncKt.s(strC3);
                                str12 = strC3;
                            }
                        } else {
                            map7 = map4;
                            map8 = map6;
                            mapS3 = map5;
                        }
                        if (map3 != null) {
                        }
                        Pair pairA3 = zg3.a(obj9, str12);
                        Pair pairA4 = zg3.a(obj10, d(sk1VarA));
                        Pair[] pairArr2 = new Pair[i3];
                        pairArr2[c] = pairA3;
                        pairArr2[1] = pairA4;
                        mapL = a.l(pairArr2);
                        if (str13 != null) {
                            mapL.put(obj8, str13);
                        }
                        w3.f(str11, ua.a(mapL));
                        return;
                    }
                    str10 = str17;
                    obj5 = "confirmed";
                    if (z3) {
                        Object obj110 = mapE.get("original");
                        obj110.getClass();
                        strF0 = (String) obj110;
                        map2 = null;
                    } else if (str8 != null) {
                        map2 = null;
                        strF0 = w53.F0(str8, '\n', null, 2, null);
                    } else {
                        map2 = null;
                        strF0 = str10;
                    }
                    if (strF0 != null) {
                        mapH2 = SettingsSyncKt.s(strF0);
                    } else {
                        mapH2 = map2;
                    }
                    if (mapH2 == null) {
                        mapH2 = a.h();
                    }
                    if (z3 != 0) {
                        map3 = mapS4;
                        mapH = map3;
                    } else if (z2) {
                        map3 = mapS4;
                    } else {
                        map3 = mapS4;
                        mapH = map;
                    }
                    mapS2 = SettingsSyncKt.s(strC);
                    if (syncMode6 == syncMode2) {
                        if (io3Var.c()) {
                            obj6 = obj2;
                            mapG = mapS2;
                        } else {
                            syncMode3 = syncMode3;
                            if (syncMode6 == SyncMode.PUSH) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            Object obj111 = obj2;
                            str6 = str6;
                            obj6 = obj111;
                            strC = strC;
                            obj3 = obj3;
                            obj4 = obj4;
                            mapH2 = mapH2;
                            ix2Var2 = ix2Var;
                            mapG = SettingsSyncKt.g(ix2Var2, mapH, mapS2, mapH2, mapH, z4);
                        }
                        if (syncMode6 != syncMode2) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        sk1VarA = kotlin.a.a(new w61() { // from class: gx2
                            @Override // defpackage.w61
                            public final Object invoke() {
                                return hx2.a(mapG);
                            }
                        });
                        if (ai1.a(mapG, mapH)) {
                            w3.f(str2, d(sk1VarA));
                            mapL2 = a.l(zg3.a("original", strC), zg3.a(obj6, d(sk1VarA)));
                            if (str8 != null) {
                                mapL2.put("legacy", str8);
                                obj11 = obj4;
                            } else {
                                obj11 = obj4;
                                if (str9 != null) {
                                    mapL2.put(obj11, strF0);
                                    obj12 = obj3;
                                    mapL2.put(obj12, str9);
                                }
                                w3.f(str3, ua.a(mapL2));
                                Object obj24 = obj11;
                                if (syncMode6 == SyncMode.PUSH) {
                                    io3Var2 = io3Var;
                                } else {
                                    io3Var2 = io3Var;
                                }
                                map4 = mapH2;
                                i2 = i;
                                obj10 = obj12;
                                syncMode4 = syncMode3;
                                obj7 = mapH;
                                map5 = mapS2;
                                z6 = z5;
                                obj8 = "etag";
                                obj9 = obj24;
                                obj13 = obj5;
                                i3 = 2;
                                c = 0;
                                str11 = str3;
                                syncMode5 = syncMode6;
                                map6 = mapG;
                                str12 = strC;
                                strB = yn3Var.m(str, str2, "text/plain", io3Var2, (16 & 16) != 0);
                                if (z6) {
                                    w3.f(str11, ua.a(a.n(mapL2, zg3.a(obj13, Boolean.TRUE))));
                                }
                            }
                            obj12 = obj3;
                            w3.f(str3, ua.a(mapL2));
                            Object obj25 = obj11;
                            if (syncMode6 == SyncMode.PUSH) {
                                io3Var2 = io3Var;
                            } else {
                                io3Var2 = io3Var;
                            }
                            map4 = mapH2;
                            i2 = i;
                            obj10 = obj12;
                            syncMode4 = syncMode3;
                            obj7 = mapH;
                            map5 = mapS2;
                            z6 = z5;
                            obj8 = "etag";
                            obj9 = obj25;
                            obj13 = obj5;
                            i3 = 2;
                            c = 0;
                            str11 = str3;
                            syncMode5 = syncMode6;
                            map6 = mapG;
                            str12 = strC;
                            strB = yn3Var.m(str, str2, "text/plain", io3Var2, (16 & 16) != 0);
                            if (z6) {
                                w3.f(str11, ua.a(a.n(mapL2, zg3.a(obj13, Boolean.TRUE))));
                            }
                        } else {
                            map4 = mapH2;
                            i2 = i;
                            syncMode4 = syncMode3;
                            obj7 = mapH;
                            map5 = mapS2;
                            z6 = z5;
                            obj8 = "etag";
                            obj9 = obj4;
                            obj10 = obj3;
                            i3 = 2;
                            c = 0;
                            str11 = str3;
                            syncMode5 = syncMode6;
                            map6 = mapG;
                            str12 = strC;
                        }
                        str13 = strB;
                        if (z6) {
                            strC2 = c(ix2Var2, str2);
                            if (ai1.a(strC2, str12)) {
                                mapS3 = map5;
                                if (!ai1.a(SettingsSyncKt.s(strC2), mapS3)) {
                                    if (syncMode5 == syncMode4) {
                                        xu.a("Local settings changed during download");
                                        return;
                                    } else {
                                        i4 = i2 + 1;
                                        syncMode6 = syncMode5;
                                        z7 = false;
                                    }
                                }
                            } else {
                                mapS3 = map5;
                            }
                            setKeySet = map6.keySet();
                            if (!vy1.a(setKeySet)) {
                                it = setKeySet.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        strT = d(sk1VarA);
                                        break;
                                    }
                                    if (((gk1) it.next()).b().length() == 0) {
                                        linkedHashMap = new LinkedHashMap();
                                        while (r4.hasNext()) {
                                            if (((gk1) entry.getKey()).b().length() > 0) {
                                                linkedHashMap.put(entry.getKey(), entry.getValue());
                                            }
                                        }
                                        strT = SettingsSyncKt.t(linkedHashMap);
                                        break;
                                    }
                                }
                            } else {
                                it = setKeySet.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        strT = d(sk1VarA);
                                        break;
                                    }
                                    if (((gk1) it.next()).b().length() == 0) {
                                        linkedHashMap = new LinkedHashMap();
                                        while (r4.hasNext()) {
                                            if (((gk1) entry.getKey()).b().length() > 0) {
                                                linkedHashMap.put(entry.getKey(), entry.getValue());
                                            }
                                        }
                                        strT = SettingsSyncKt.t(linkedHashMap);
                                        break;
                                    }
                                }
                            }
                            w3.f(str2, strT);
                            ix2Var2.b(str2);
                            while (r1.hasNext()) {
                                if (SettingsSyncKt.a.contains(gk1Var.b())) {
                                    map9 = map6;
                                    if (map9.containsKey(gk1Var)) {
                                    }
                                    map6 = map9;
                                }
                            }
                            map7 = map4;
                            map8 = map6;
                            strC3 = c(ix2Var2, str2);
                            if (!ai1.a(strC3, str12)) {
                                mapS3 = SettingsSyncKt.s(strC3);
                                str12 = strC3;
                            }
                        } else {
                            map7 = map4;
                            map8 = map6;
                            mapS3 = map5;
                        }
                        if (map3 != null) {
                        }
                        Pair pairA5 = zg3.a(obj9, str12);
                        Pair pairA6 = zg3.a(obj10, d(sk1VarA));
                        Pair[] pairArr3 = new Pair[i3];
                        pairArr3[c] = pairA5;
                        pairArr3[1] = pairA6;
                        mapL = a.l(pairArr3);
                        if (str13 != null) {
                            mapL.put(obj8, str13);
                        }
                        w3.f(str11, ua.a(mapL));
                        return;
                    }
                    obj6 = obj2;
                    mapG = mapH;
                    ix2Var2 = ix2Var;
                    if (syncMode6 != syncMode2) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    sk1VarA = kotlin.a.a(new w61() { // from class: gx2
                        @Override // defpackage.w61
                        public final Object invoke() {
                            return hx2.a(mapG);
                        }
                    });
                    if (ai1.a(mapG, mapH)) {
                        w3.f(str2, d(sk1VarA));
                        mapL2 = a.l(zg3.a("original", strC), zg3.a(obj6, d(sk1VarA)));
                        if (str8 != null) {
                            mapL2.put("legacy", str8);
                            obj11 = obj4;
                        } else {
                            obj11 = obj4;
                            if (str9 != null) {
                                mapL2.put(obj11, strF0);
                                obj12 = obj3;
                                mapL2.put(obj12, str9);
                            }
                            w3.f(str3, ua.a(mapL2));
                            Object obj26 = obj11;
                            if (syncMode6 == SyncMode.PUSH) {
                                io3Var2 = io3Var;
                            } else {
                                io3Var2 = io3Var;
                            }
                            map4 = mapH2;
                            i2 = i;
                            obj10 = obj12;
                            syncMode4 = syncMode3;
                            obj7 = mapH;
                            map5 = mapS2;
                            z6 = z5;
                            obj8 = "etag";
                            obj9 = obj26;
                            obj13 = obj5;
                            i3 = 2;
                            c = 0;
                            str11 = str3;
                            syncMode5 = syncMode6;
                            map6 = mapG;
                            str12 = strC;
                            strB = yn3Var.m(str, str2, "text/plain", io3Var2, (16 & 16) != 0);
                            if (z6) {
                                w3.f(str11, ua.a(a.n(mapL2, zg3.a(obj13, Boolean.TRUE))));
                            }
                        }
                        obj12 = obj3;
                        w3.f(str3, ua.a(mapL2));
                        Object obj27 = obj11;
                        if (syncMode6 == SyncMode.PUSH) {
                            io3Var2 = io3Var;
                        } else {
                            io3Var2 = io3Var;
                        }
                        map4 = mapH2;
                        i2 = i;
                        obj10 = obj12;
                        syncMode4 = syncMode3;
                        obj7 = mapH;
                        map5 = mapS2;
                        z6 = z5;
                        obj8 = "etag";
                        obj9 = obj27;
                        obj13 = obj5;
                        i3 = 2;
                        c = 0;
                        str11 = str3;
                        syncMode5 = syncMode6;
                        map6 = mapG;
                        str12 = strC;
                        strB = yn3Var.m(str, str2, "text/plain", io3Var2, (16 & 16) != 0);
                        if (z6) {
                            w3.f(str11, ua.a(a.n(mapL2, zg3.a(obj13, Boolean.TRUE))));
                        }
                    } else {
                        map4 = mapH2;
                        i2 = i;
                        syncMode4 = syncMode3;
                        obj7 = mapH;
                        map5 = mapS2;
                        z6 = z5;
                        obj8 = "etag";
                        obj9 = obj4;
                        obj10 = obj3;
                        i3 = 2;
                        c = 0;
                        str11 = str3;
                        syncMode5 = syncMode6;
                        map6 = mapG;
                        str12 = strC;
                    }
                    str13 = strB;
                    if (z6) {
                        strC2 = c(ix2Var2, str2);
                        if (ai1.a(strC2, str12)) {
                            mapS3 = map5;
                            if (!ai1.a(SettingsSyncKt.s(strC2), mapS3)) {
                                if (syncMode5 == syncMode4) {
                                    xu.a("Local settings changed during download");
                                    return;
                                } else {
                                    i4 = i2 + 1;
                                    syncMode6 = syncMode5;
                                    z7 = false;
                                }
                            }
                        } else {
                            mapS3 = map5;
                        }
                        setKeySet = map6.keySet();
                        if (!vy1.a(setKeySet)) {
                            it = setKeySet.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    strT = d(sk1VarA);
                                    break;
                                }
                                if (((gk1) it.next()).b().length() == 0) {
                                    linkedHashMap = new LinkedHashMap();
                                    while (r4.hasNext()) {
                                        if (((gk1) entry.getKey()).b().length() > 0) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    strT = SettingsSyncKt.t(linkedHashMap);
                                    break;
                                }
                            }
                        } else {
                            it = setKeySet.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    strT = d(sk1VarA);
                                    break;
                                }
                                if (((gk1) it.next()).b().length() == 0) {
                                    linkedHashMap = new LinkedHashMap();
                                    while (r4.hasNext()) {
                                        if (((gk1) entry.getKey()).b().length() > 0) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    strT = SettingsSyncKt.t(linkedHashMap);
                                    break;
                                }
                            }
                        }
                        w3.f(str2, strT);
                        ix2Var2.b(str2);
                        while (r1.hasNext()) {
                            if (SettingsSyncKt.a.contains(gk1Var.b())) {
                                map9 = map6;
                                if (map9.containsKey(gk1Var)) {
                                }
                                map6 = map9;
                            }
                        }
                        map7 = map4;
                        map8 = map6;
                        strC3 = c(ix2Var2, str2);
                        if (!ai1.a(strC3, str12)) {
                            mapS3 = SettingsSyncKt.s(strC3);
                            str12 = strC3;
                        }
                    } else {
                        map7 = map4;
                        map8 = map6;
                        mapS3 = map5;
                    }
                    if (map3 != null) {
                    }
                    Pair pairA7 = zg3.a(obj9, str12);
                    Pair pairA8 = zg3.a(obj10, d(sk1VarA));
                    Pair[] pairArr4 = new Pair[i3];
                    pairArr4[c] = pairA7;
                    pairArr4[1] = pairA8;
                    mapL = a.l(pairArr4);
                    if (str13 != null) {
                        mapL.put(obj8, str13);
                    }
                    w3.f(str11, ua.a(mapL));
                    return;
                }
                obj2 = "target";
                obj3 = "remote";
                str9 = str16;
                obj4 = "local";
                if (io3Var.c()) {
                    mapH = null;
                } else {
                    mapH = null;
                }
                strC = c(ix2Var2, str2);
                syncMode3 = SyncMode.SYNC;
                if (syncMode6 != syncMode3) {
                }
                if (str9 != null) {
                    mapS = SettingsSyncKt.s(str9);
                } else {
                    mapS = null;
                }
                if (io3Var.f()) {
                    if (mapS == null) {
                        xu.a(str5);
                        return;
                    }
                    mapH = mapS;
                } else if (mapH == null) {
                    mapH = a.h();
                }
                strB = io3Var.b();
                map = mapS;
                if (syncMode6 != syncMode3) {
                    str10 = str17;
                    obj5 = "confirmed";
                } else {
                    str10 = str17;
                    obj5 = "confirmed";
                }
                if (z3) {
                    Object obj112 = mapE.get("original");
                    obj112.getClass();
                    strF0 = (String) obj112;
                    map2 = null;
                } else if (str8 != null) {
                    map2 = null;
                    strF0 = w53.F0(str8, '\n', null, 2, null);
                } else {
                    map2 = null;
                    strF0 = str10;
                }
                if (strF0 != null) {
                    mapH2 = SettingsSyncKt.s(strF0);
                } else {
                    mapH2 = map2;
                }
                if (mapH2 == null) {
                    mapH2 = a.h();
                }
                if (z3 != 0) {
                    map3 = mapS4;
                    mapH = map3;
                } else if (z2) {
                    map3 = mapS4;
                } else {
                    map3 = mapS4;
                    mapH = map;
                }
                mapS2 = SettingsSyncKt.s(strC);
                if (syncMode6 == syncMode2) {
                    if (io3Var.c()) {
                        obj6 = obj2;
                        mapG = mapS2;
                    } else {
                        syncMode3 = syncMode3;
                        if (syncMode6 == SyncMode.PUSH) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        Object obj113 = obj2;
                        str6 = str6;
                        obj6 = obj113;
                        strC = strC;
                        obj3 = obj3;
                        obj4 = obj4;
                        mapH2 = mapH2;
                        ix2Var2 = ix2Var;
                        mapG = SettingsSyncKt.g(ix2Var2, mapH, mapS2, mapH2, mapH, z4);
                    }
                    if (syncMode6 != syncMode2) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    sk1VarA = kotlin.a.a(new w61() { // from class: gx2
                        @Override // defpackage.w61
                        public final Object invoke() {
                            return hx2.a(mapG);
                        }
                    });
                    if (ai1.a(mapG, mapH)) {
                        w3.f(str2, d(sk1VarA));
                        mapL2 = a.l(zg3.a("original", strC), zg3.a(obj6, d(sk1VarA)));
                        if (str8 != null) {
                            mapL2.put("legacy", str8);
                            obj11 = obj4;
                        } else {
                            obj11 = obj4;
                            if (str9 != null) {
                                mapL2.put(obj11, strF0);
                                obj12 = obj3;
                                mapL2.put(obj12, str9);
                            }
                            w3.f(str3, ua.a(mapL2));
                            Object obj28 = obj11;
                            if (syncMode6 == SyncMode.PUSH) {
                                io3Var2 = io3Var;
                            } else {
                                io3Var2 = io3Var;
                            }
                            map4 = mapH2;
                            i2 = i;
                            obj10 = obj12;
                            syncMode4 = syncMode3;
                            obj7 = mapH;
                            map5 = mapS2;
                            z6 = z5;
                            obj8 = "etag";
                            obj9 = obj28;
                            obj13 = obj5;
                            i3 = 2;
                            c = 0;
                            str11 = str3;
                            syncMode5 = syncMode6;
                            map6 = mapG;
                            str12 = strC;
                            strB = yn3Var.m(str, str2, "text/plain", io3Var2, (16 & 16) != 0);
                            if (z6) {
                                w3.f(str11, ua.a(a.n(mapL2, zg3.a(obj13, Boolean.TRUE))));
                            }
                        }
                        obj12 = obj3;
                        w3.f(str3, ua.a(mapL2));
                        Object obj29 = obj11;
                        if (syncMode6 == SyncMode.PUSH) {
                            io3Var2 = io3Var;
                        } else {
                            io3Var2 = io3Var;
                        }
                        map4 = mapH2;
                        i2 = i;
                        obj10 = obj12;
                        syncMode4 = syncMode3;
                        obj7 = mapH;
                        map5 = mapS2;
                        z6 = z5;
                        obj8 = "etag";
                        obj9 = obj29;
                        obj13 = obj5;
                        i3 = 2;
                        c = 0;
                        str11 = str3;
                        syncMode5 = syncMode6;
                        map6 = mapG;
                        str12 = strC;
                        strB = yn3Var.m(str, str2, "text/plain", io3Var2, (16 & 16) != 0);
                        if (z6) {
                            w3.f(str11, ua.a(a.n(mapL2, zg3.a(obj13, Boolean.TRUE))));
                        }
                    } else {
                        map4 = mapH2;
                        i2 = i;
                        syncMode4 = syncMode3;
                        obj7 = mapH;
                        map5 = mapS2;
                        z6 = z5;
                        obj8 = "etag";
                        obj9 = obj4;
                        obj10 = obj3;
                        i3 = 2;
                        c = 0;
                        str11 = str3;
                        syncMode5 = syncMode6;
                        map6 = mapG;
                        str12 = strC;
                    }
                    str13 = strB;
                    if (z6) {
                        strC2 = c(ix2Var2, str2);
                        if (ai1.a(strC2, str12)) {
                            mapS3 = map5;
                            if (!ai1.a(SettingsSyncKt.s(strC2), mapS3)) {
                                if (syncMode5 == syncMode4) {
                                    xu.a("Local settings changed during download");
                                    return;
                                } else {
                                    i4 = i2 + 1;
                                    syncMode6 = syncMode5;
                                    z7 = false;
                                }
                            }
                        } else {
                            mapS3 = map5;
                        }
                        setKeySet = map6.keySet();
                        if (!vy1.a(setKeySet)) {
                            it = setKeySet.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    strT = d(sk1VarA);
                                    break;
                                }
                                if (((gk1) it.next()).b().length() == 0) {
                                    linkedHashMap = new LinkedHashMap();
                                    while (r4.hasNext()) {
                                        if (((gk1) entry.getKey()).b().length() > 0) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    strT = SettingsSyncKt.t(linkedHashMap);
                                    break;
                                }
                            }
                        } else {
                            it = setKeySet.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    strT = d(sk1VarA);
                                    break;
                                }
                                if (((gk1) it.next()).b().length() == 0) {
                                    linkedHashMap = new LinkedHashMap();
                                    while (r4.hasNext()) {
                                        if (((gk1) entry.getKey()).b().length() > 0) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    strT = SettingsSyncKt.t(linkedHashMap);
                                    break;
                                }
                            }
                        }
                        w3.f(str2, strT);
                        ix2Var2.b(str2);
                        while (r1.hasNext()) {
                            if (SettingsSyncKt.a.contains(gk1Var.b())) {
                                map9 = map6;
                                if (map9.containsKey(gk1Var)) {
                                }
                                map6 = map9;
                            }
                        }
                        map7 = map4;
                        map8 = map6;
                        strC3 = c(ix2Var2, str2);
                        if (!ai1.a(strC3, str12)) {
                            mapS3 = SettingsSyncKt.s(strC3);
                            str12 = strC3;
                        }
                    } else {
                        map7 = map4;
                        map8 = map6;
                        mapS3 = map5;
                    }
                    if (map3 != null) {
                    }
                    Pair pairA9 = zg3.a(obj9, str12);
                    Pair pairA10 = zg3.a(obj10, d(sk1VarA));
                    Pair[] pairArr5 = new Pair[i3];
                    pairArr5[c] = pairA9;
                    pairArr5[1] = pairA10;
                    mapL = a.l(pairArr5);
                    if (str13 != null) {
                        mapL.put(obj8, str13);
                    }
                    w3.f(str11, ua.a(mapL));
                    return;
                }
                obj6 = obj2;
                mapG = mapH;
                ix2Var2 = ix2Var;
                if (syncMode6 != syncMode2) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                sk1VarA = kotlin.a.a(new w61() { // from class: gx2
                    @Override // defpackage.w61
                    public final Object invoke() {
                        return hx2.a(mapG);
                    }
                });
                if (ai1.a(mapG, mapH)) {
                    w3.f(str2, d(sk1VarA));
                    mapL2 = a.l(zg3.a("original", strC), zg3.a(obj6, d(sk1VarA)));
                    if (str8 != null) {
                        mapL2.put("legacy", str8);
                        obj11 = obj4;
                    } else {
                        obj11 = obj4;
                        if (str9 != null) {
                            mapL2.put(obj11, strF0);
                            obj12 = obj3;
                            mapL2.put(obj12, str9);
                        }
                        w3.f(str3, ua.a(mapL2));
                        Object obj210 = obj11;
                        if (syncMode6 == SyncMode.PUSH) {
                            io3Var2 = io3Var;
                        } else {
                            io3Var2 = io3Var;
                        }
                        map4 = mapH2;
                        i2 = i;
                        obj10 = obj12;
                        syncMode4 = syncMode3;
                        obj7 = mapH;
                        map5 = mapS2;
                        z6 = z5;
                        obj8 = "etag";
                        obj9 = obj210;
                        obj13 = obj5;
                        i3 = 2;
                        c = 0;
                        str11 = str3;
                        syncMode5 = syncMode6;
                        map6 = mapG;
                        str12 = strC;
                        strB = yn3Var.m(str, str2, "text/plain", io3Var2, (16 & 16) != 0);
                        if (z6) {
                            w3.f(str11, ua.a(a.n(mapL2, zg3.a(obj13, Boolean.TRUE))));
                        }
                    }
                    obj12 = obj3;
                    w3.f(str3, ua.a(mapL2));
                    Object obj211 = obj11;
                    if (syncMode6 == SyncMode.PUSH) {
                        io3Var2 = io3Var;
                    } else {
                        io3Var2 = io3Var;
                    }
                    map4 = mapH2;
                    i2 = i;
                    obj10 = obj12;
                    syncMode4 = syncMode3;
                    obj7 = mapH;
                    map5 = mapS2;
                    z6 = z5;
                    obj8 = "etag";
                    obj9 = obj211;
                    obj13 = obj5;
                    i3 = 2;
                    c = 0;
                    str11 = str3;
                    syncMode5 = syncMode6;
                    map6 = mapG;
                    str12 = strC;
                    strB = yn3Var.m(str, str2, "text/plain", io3Var2, (16 & 16) != 0);
                    if (z6) {
                        w3.f(str11, ua.a(a.n(mapL2, zg3.a(obj13, Boolean.TRUE))));
                    }
                } else {
                    map4 = mapH2;
                    i2 = i;
                    syncMode4 = syncMode3;
                    obj7 = mapH;
                    map5 = mapS2;
                    z6 = z5;
                    obj8 = "etag";
                    obj9 = obj4;
                    obj10 = obj3;
                    i3 = 2;
                    c = 0;
                    str11 = str3;
                    syncMode5 = syncMode6;
                    map6 = mapG;
                    str12 = strC;
                }
                str13 = strB;
                if (z6) {
                    strC2 = c(ix2Var2, str2);
                    if (ai1.a(strC2, str12)) {
                        mapS3 = map5;
                        if (!ai1.a(SettingsSyncKt.s(strC2), mapS3)) {
                            if (syncMode5 == syncMode4) {
                                xu.a("Local settings changed during download");
                                return;
                            } else {
                                i4 = i2 + 1;
                                syncMode6 = syncMode5;
                                z7 = false;
                            }
                        }
                    } else {
                        mapS3 = map5;
                    }
                    setKeySet = map6.keySet();
                    if (!vy1.a(setKeySet)) {
                        it = setKeySet.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                strT = d(sk1VarA);
                                break;
                            }
                            if (((gk1) it.next()).b().length() == 0) {
                                linkedHashMap = new LinkedHashMap();
                                while (r4.hasNext()) {
                                    if (((gk1) entry.getKey()).b().length() > 0) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                strT = SettingsSyncKt.t(linkedHashMap);
                                break;
                            }
                        }
                    } else {
                        it = setKeySet.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                strT = d(sk1VarA);
                                break;
                            }
                            if (((gk1) it.next()).b().length() == 0) {
                                linkedHashMap = new LinkedHashMap();
                                while (r4.hasNext()) {
                                    if (((gk1) entry.getKey()).b().length() > 0) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                strT = SettingsSyncKt.t(linkedHashMap);
                                break;
                            }
                        }
                    }
                    w3.f(str2, strT);
                    ix2Var2.b(str2);
                    while (r1.hasNext()) {
                        if (SettingsSyncKt.a.contains(gk1Var.b())) {
                            map9 = map6;
                            if (map9.containsKey(gk1Var)) {
                            }
                            map6 = map9;
                        }
                    }
                    map7 = map4;
                    map8 = map6;
                    strC3 = c(ix2Var2, str2);
                    if (!ai1.a(strC3, str12)) {
                        mapS3 = SettingsSyncKt.s(strC3);
                        str12 = strC3;
                    }
                } else {
                    map7 = map4;
                    map8 = map6;
                    mapS3 = map5;
                }
                if (map3 != null) {
                }
                Pair pairA11 = zg3.a(obj9, str12);
                Pair pairA12 = zg3.a(obj10, d(sk1VarA));
                Pair[] pairArr6 = new Pair[i3];
                pairArr6[c] = pairA11;
                pairArr6[1] = pairA12;
                mapL = a.l(pairArr6);
                if (str13 != null) {
                    mapL.put(obj8, str13);
                }
                w3.f(str11, ua.a(mapL));
                return;
            }
            str5 = "Required value was null.";
            syncMode2 = SyncMode.PULL;
            str7 = str4;
            if (syncMode6 != syncMode2) {
                z = true;
            } else {
                z = false;
            }
            i = i4;
            io3VarG = yn3Var.g(str, str2, z, str6);
            if (mapE == null) {
                io3Var = io3VarG;
                str8 = str7;
            } else {
                obj = mapE.get("legacy");
                io3Var = io3VarG;
                if (obj instanceof String) {
                    str8 = (String) obj;
                } else {
                    str8 = null;
                }
            }
            if (str8 == null) {
                obj2 = "target";
                obj3 = "remote";
                str9 = str16;
                obj4 = "local";
            } else {
                obj2 = "target";
                obj3 = "remote";
                str9 = str16;
                obj4 = "local";
            }
            if (io3Var.c()) {
                mapH = null;
            } else {
                mapH = null;
            }
            strC = c(ix2Var2, str2);
            syncMode3 = SyncMode.SYNC;
            if (syncMode6 != syncMode3) {
            }
            if (str9 != null) {
                mapS = SettingsSyncKt.s(str9);
            } else {
                mapS = null;
            }
            if (io3Var.f()) {
                if (mapS == null) {
                    xu.a(str5);
                    return;
                }
                mapH = mapS;
            } else if (mapH == null) {
                mapH = a.h();
            }
            strB = io3Var.b();
            map = mapS;
            if (syncMode6 != syncMode3) {
                str10 = str17;
                obj5 = "confirmed";
            } else {
                str10 = str17;
                obj5 = "confirmed";
            }
            if (z3) {
                Object obj114 = mapE.get("original");
                obj114.getClass();
                strF0 = (String) obj114;
                map2 = null;
            } else if (str8 != null) {
                map2 = null;
                strF0 = w53.F0(str8, '\n', null, 2, null);
            } else {
                map2 = null;
                strF0 = str10;
            }
            if (strF0 != null) {
                mapH2 = SettingsSyncKt.s(strF0);
            } else {
                mapH2 = map2;
            }
            if (mapH2 == null) {
                mapH2 = a.h();
            }
            if (z3 != 0) {
                map3 = mapS4;
                mapH = map3;
            } else if (z2) {
                map3 = mapS4;
            } else {
                map3 = mapS4;
                mapH = map;
            }
            mapS2 = SettingsSyncKt.s(strC);
            if (syncMode6 == syncMode2) {
                if (io3Var.c()) {
                    obj6 = obj2;
                    mapG = mapS2;
                } else {
                    syncMode3 = syncMode3;
                    if (syncMode6 == SyncMode.PUSH) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    Object obj115 = obj2;
                    str6 = str6;
                    obj6 = obj115;
                    strC = strC;
                    obj3 = obj3;
                    obj4 = obj4;
                    mapH2 = mapH2;
                    ix2Var2 = ix2Var;
                    mapG = SettingsSyncKt.g(ix2Var2, mapH, mapS2, mapH2, mapH, z4);
                }
                if (syncMode6 != syncMode2) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                sk1VarA = kotlin.a.a(new w61() { // from class: gx2
                    @Override // defpackage.w61
                    public final Object invoke() {
                        return hx2.a(mapG);
                    }
                });
                if (ai1.a(mapG, mapH)) {
                    w3.f(str2, d(sk1VarA));
                    mapL2 = a.l(zg3.a("original", strC), zg3.a(obj6, d(sk1VarA)));
                    if (str8 != null) {
                        mapL2.put("legacy", str8);
                        obj11 = obj4;
                    } else {
                        obj11 = obj4;
                        if (str9 != null) {
                            mapL2.put(obj11, strF0);
                            obj12 = obj3;
                            mapL2.put(obj12, str9);
                        }
                        w3.f(str3, ua.a(mapL2));
                        Object obj212 = obj11;
                        if (syncMode6 == SyncMode.PUSH) {
                            io3Var2 = io3Var;
                        } else {
                            io3Var2 = io3Var;
                        }
                        map4 = mapH2;
                        i2 = i;
                        obj10 = obj12;
                        syncMode4 = syncMode3;
                        obj7 = mapH;
                        map5 = mapS2;
                        z6 = z5;
                        obj8 = "etag";
                        obj9 = obj212;
                        obj13 = obj5;
                        i3 = 2;
                        c = 0;
                        str11 = str3;
                        syncMode5 = syncMode6;
                        map6 = mapG;
                        str12 = strC;
                        strB = yn3Var.m(str, str2, "text/plain", io3Var2, (16 & 16) != 0);
                        if (z6) {
                            w3.f(str11, ua.a(a.n(mapL2, zg3.a(obj13, Boolean.TRUE))));
                        }
                    }
                    obj12 = obj3;
                    w3.f(str3, ua.a(mapL2));
                    Object obj213 = obj11;
                    if (syncMode6 == SyncMode.PUSH) {
                        io3Var2 = io3Var;
                    } else {
                        io3Var2 = io3Var;
                    }
                    map4 = mapH2;
                    i2 = i;
                    obj10 = obj12;
                    syncMode4 = syncMode3;
                    obj7 = mapH;
                    map5 = mapS2;
                    z6 = z5;
                    obj8 = "etag";
                    obj9 = obj213;
                    obj13 = obj5;
                    i3 = 2;
                    c = 0;
                    str11 = str3;
                    syncMode5 = syncMode6;
                    map6 = mapG;
                    str12 = strC;
                    strB = yn3Var.m(str, str2, "text/plain", io3Var2, (16 & 16) != 0);
                    if (z6) {
                        w3.f(str11, ua.a(a.n(mapL2, zg3.a(obj13, Boolean.TRUE))));
                    }
                } else {
                    map4 = mapH2;
                    i2 = i;
                    syncMode4 = syncMode3;
                    obj7 = mapH;
                    map5 = mapS2;
                    z6 = z5;
                    obj8 = "etag";
                    obj9 = obj4;
                    obj10 = obj3;
                    i3 = 2;
                    c = 0;
                    str11 = str3;
                    syncMode5 = syncMode6;
                    map6 = mapG;
                    str12 = strC;
                }
                str13 = strB;
                if (z6) {
                    strC2 = c(ix2Var2, str2);
                    if (ai1.a(strC2, str12)) {
                        mapS3 = map5;
                        if (!ai1.a(SettingsSyncKt.s(strC2), mapS3)) {
                            if (syncMode5 == syncMode4) {
                                xu.a("Local settings changed during download");
                                return;
                            } else {
                                i4 = i2 + 1;
                                syncMode6 = syncMode5;
                                z7 = false;
                            }
                        }
                    } else {
                        mapS3 = map5;
                    }
                    setKeySet = map6.keySet();
                    if (!vy1.a(setKeySet)) {
                        it = setKeySet.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                strT = d(sk1VarA);
                                break;
                            }
                            if (((gk1) it.next()).b().length() == 0) {
                                linkedHashMap = new LinkedHashMap();
                                while (r4.hasNext()) {
                                    if (((gk1) entry.getKey()).b().length() > 0) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                strT = SettingsSyncKt.t(linkedHashMap);
                                break;
                            }
                        }
                    } else {
                        it = setKeySet.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                strT = d(sk1VarA);
                                break;
                            }
                            if (((gk1) it.next()).b().length() == 0) {
                                linkedHashMap = new LinkedHashMap();
                                while (r4.hasNext()) {
                                    if (((gk1) entry.getKey()).b().length() > 0) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                strT = SettingsSyncKt.t(linkedHashMap);
                                break;
                            }
                        }
                    }
                    w3.f(str2, strT);
                    ix2Var2.b(str2);
                    while (r1.hasNext()) {
                        if (SettingsSyncKt.a.contains(gk1Var.b())) {
                            map9 = map6;
                            if (map9.containsKey(gk1Var)) {
                            }
                            map6 = map9;
                        }
                    }
                    map7 = map4;
                    map8 = map6;
                    strC3 = c(ix2Var2, str2);
                    if (!ai1.a(strC3, str12)) {
                        mapS3 = SettingsSyncKt.s(strC3);
                        str12 = strC3;
                    }
                } else {
                    map7 = map4;
                    map8 = map6;
                    mapS3 = map5;
                }
                if (map3 != null) {
                }
                Pair pairA13 = zg3.a(obj9, str12);
                Pair pairA14 = zg3.a(obj10, d(sk1VarA));
                Pair[] pairArr7 = new Pair[i3];
                pairArr7[c] = pairA13;
                pairArr7[1] = pairA14;
                mapL = a.l(pairArr7);
                if (str13 != null) {
                    mapL.put(obj8, str13);
                }
                w3.f(str11, ua.a(mapL));
                return;
            }
            obj6 = obj2;
            mapG = mapH;
            ix2Var2 = ix2Var;
            if (syncMode6 != syncMode2) {
                z5 = true;
            } else {
                z5 = true;
            }
            sk1VarA = kotlin.a.a(new w61() { // from class: gx2
                @Override // defpackage.w61
                public final Object invoke() {
                    return hx2.a(mapG);
                }
            });
            if (ai1.a(mapG, mapH)) {
                w3.f(str2, d(sk1VarA));
                mapL2 = a.l(zg3.a("original", strC), zg3.a(obj6, d(sk1VarA)));
                if (str8 != null) {
                    mapL2.put("legacy", str8);
                    obj11 = obj4;
                } else {
                    obj11 = obj4;
                    if (str9 != null) {
                        mapL2.put(obj11, strF0);
                        obj12 = obj3;
                        mapL2.put(obj12, str9);
                    }
                    w3.f(str3, ua.a(mapL2));
                    Object obj214 = obj11;
                    if (syncMode6 == SyncMode.PUSH) {
                        io3Var2 = io3Var;
                    } else {
                        io3Var2 = io3Var;
                    }
                    map4 = mapH2;
                    i2 = i;
                    obj10 = obj12;
                    syncMode4 = syncMode3;
                    obj7 = mapH;
                    map5 = mapS2;
                    z6 = z5;
                    obj8 = "etag";
                    obj9 = obj214;
                    obj13 = obj5;
                    i3 = 2;
                    c = 0;
                    str11 = str3;
                    syncMode5 = syncMode6;
                    map6 = mapG;
                    str12 = strC;
                    strB = yn3Var.m(str, str2, "text/plain", io3Var2, (16 & 16) != 0);
                    if (z6) {
                        w3.f(str11, ua.a(a.n(mapL2, zg3.a(obj13, Boolean.TRUE))));
                    }
                }
                obj12 = obj3;
                w3.f(str3, ua.a(mapL2));
                Object obj215 = obj11;
                if (syncMode6 == SyncMode.PUSH) {
                    io3Var2 = io3Var;
                } else {
                    io3Var2 = io3Var;
                }
                map4 = mapH2;
                i2 = i;
                obj10 = obj12;
                syncMode4 = syncMode3;
                obj7 = mapH;
                map5 = mapS2;
                z6 = z5;
                obj8 = "etag";
                obj9 = obj215;
                obj13 = obj5;
                i3 = 2;
                c = 0;
                str11 = str3;
                syncMode5 = syncMode6;
                map6 = mapG;
                str12 = strC;
                strB = yn3Var.m(str, str2, "text/plain", io3Var2, (16 & 16) != 0);
                if (z6) {
                    w3.f(str11, ua.a(a.n(mapL2, zg3.a(obj13, Boolean.TRUE))));
                }
            } else {
                map4 = mapH2;
                i2 = i;
                syncMode4 = syncMode3;
                obj7 = mapH;
                map5 = mapS2;
                z6 = z5;
                obj8 = "etag";
                obj9 = obj4;
                obj10 = obj3;
                i3 = 2;
                c = 0;
                str11 = str3;
                syncMode5 = syncMode6;
                map6 = mapG;
                str12 = strC;
            }
            str13 = strB;
            if (z6) {
                strC2 = c(ix2Var2, str2);
                if (ai1.a(strC2, str12)) {
                    mapS3 = map5;
                    if (!ai1.a(SettingsSyncKt.s(strC2), mapS3)) {
                        if (syncMode5 == syncMode4) {
                            xu.a("Local settings changed during download");
                            return;
                        } else {
                            i4 = i2 + 1;
                            syncMode6 = syncMode5;
                            z7 = false;
                        }
                    }
                } else {
                    mapS3 = map5;
                }
                setKeySet = map6.keySet();
                if (!vy1.a(setKeySet)) {
                    it = setKeySet.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            strT = d(sk1VarA);
                            break;
                        }
                        if (((gk1) it.next()).b().length() == 0) {
                            linkedHashMap = new LinkedHashMap();
                            while (r4.hasNext()) {
                                if (((gk1) entry.getKey()).b().length() > 0) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            strT = SettingsSyncKt.t(linkedHashMap);
                            break;
                        }
                    }
                } else {
                    it = setKeySet.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            strT = d(sk1VarA);
                            break;
                        }
                        if (((gk1) it.next()).b().length() == 0) {
                            linkedHashMap = new LinkedHashMap();
                            while (r4.hasNext()) {
                                if (((gk1) entry.getKey()).b().length() > 0) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            strT = SettingsSyncKt.t(linkedHashMap);
                            break;
                        }
                    }
                }
                w3.f(str2, strT);
                ix2Var2.b(str2);
                while (r1.hasNext()) {
                    if (SettingsSyncKt.a.contains(gk1Var.b())) {
                        map9 = map6;
                        if (map9.containsKey(gk1Var)) {
                        }
                        map6 = map9;
                    }
                }
                map7 = map4;
                map8 = map6;
                strC3 = c(ix2Var2, str2);
                if (!ai1.a(strC3, str12)) {
                    mapS3 = SettingsSyncKt.s(strC3);
                    str12 = strC3;
                }
            } else {
                map7 = map4;
                map8 = map6;
                mapS3 = map5;
            }
            if (map3 != null) {
            }
            Pair pairA15 = zg3.a(obj9, str12);
            Pair pairA16 = zg3.a(obj10, d(sk1VarA));
            Pair[] pairArr8 = new Pair[i3];
            pairArr8[c] = pairA15;
            pairArr8[1] = pairA16;
            mapL = a.l(pairArr8);
            if (str13 != null) {
                mapL.put(obj8, str13);
            }
            w3.f(str11, ua.a(mapL));
            return;
        }
    }
}
