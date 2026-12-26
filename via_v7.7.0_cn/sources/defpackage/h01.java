package defpackage;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class h01 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return d00.d(((qa) obj).c(), ((qa) obj2).c());
        }
    }

    public static CharSequence a(qa qaVar) {
        qaVar.getClass();
        return sa.a.g(qaVar.c(), qaVar.b(), qaVar.a());
    }

    public static boolean b(String str) {
        str.getClass();
        return str.length() > 0;
    }

    public static qa c(String str) {
        str.getClass();
        qa qaVarC = sa.a.c(str);
        if (qaVarC != null) {
            return qaVarC;
        }
        py1.a("Invalid favorites file");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    public static final Map g(Map map, Map map2, Map map3) {
        Map mapC = nq1.c();
        for (String str : jw2.h(map2.keySet(), map3.keySet())) {
            qa qaVar = (qa) map.get(str);
            qa qaVar2 = (qa) map2.get(str);
            qa qaVar3 = (qa) map3.get(str);
            if (ai1.a(qaVar2, qaVar)) {
                qaVar2 = qaVar3;
            } else if (!ai1.a(qaVar3, qaVar) && qaVar3 != null) {
                if (qaVar2 == null || qaVar == null) {
                    qaVar2 = qaVar3;
                } else {
                    qaVar2 = new qa(str, ai1.a(qaVar3.b(), qaVar.b()) ? qaVar2.b() : qaVar3.b(), qaVar3.a() == qaVar.a() ? qaVar2.a() : qaVar3.a());
                }
            }
            if (qaVar2 != null) {
                mapC.put(str, qaVar2);
            }
        }
        return nq1.b(mapC);
    }

    public static final Map h(String str) {
        fv2 fv2VarW = pv2.w(pv2.p(w53.f0(str), new y61() { // from class: e01
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return Boolean.valueOf(h01.b((String) obj));
            }
        }), new y61() { // from class: f01
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return h01.c((String) obj);
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : fv2VarW) {
            linkedHashMap.put(((qa) obj).c(), obj);
        }
        return linkedHashMap;
    }

    public static final String i(Map map) {
        return tz.P(tz.X(map.values(), new a()), "\n", null, null, 0, null, new y61() { // from class: g01
            @Override // defpackage.y61
            public final Object invoke(Object obj) {
                return h01.a((qa) obj);
            }
        }, 30, null);
    }
}
