package defpackage;

import com.tuyafeng.wormhole.LegacyBackupFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ic0 {
    public static Map a(r82 r82Var, lk lkVar, o03 o03Var, ae aeVar, tl2 tl2Var, cj cjVar) {
        String strA;
        List<hc0> listD = d(r82Var, lkVar, o03Var, aeVar, tl2Var, cjVar, null);
        HashMap map = new HashMap();
        for (hc0 hc0Var : listD) {
            try {
                strA = hc0Var.a();
            } catch (RuntimeException unused) {
                he3.i("Could not export legacy backup field %s", hc0Var.getKey());
                strA = null;
            }
            String key = hc0Var.getKey();
            if (strA == null) {
                strA = "";
            }
            map.put(key, strA);
        }
        return map;
    }

    public static boolean b(r82 r82Var, lk lkVar, o03 o03Var, ae aeVar, tl2 tl2Var, cj cjVar, String str) {
        Map mapL;
        if (str == null || str.isEmpty() || (mapL = LegacyBackupFormat.a.l(str)) == null) {
            return false;
        }
        boolean z = false;
        for (hc0 hc0Var : d(r82Var, lkVar, o03Var, aeVar, tl2Var, cjVar, mapL.containsKey("kvdata") ? null : lkVar.v())) {
            Object obj = mapL.get(hc0Var.getKey());
            if ((obj instanceof String) && !((String) obj).isEmpty()) {
                try {
                    if (hc0Var.b((String) obj)) {
                        z = true;
                    }
                } catch (RuntimeException unused) {
                    he3.i("Could not restore legacy backup field %s", hc0Var.getKey());
                }
            }
        }
        return z;
    }

    public static boolean c(String str) {
        return str == null || str.isEmpty() || "null".equals(str);
    }

    public static List d(r82 r82Var, lk lkVar, o03 o03Var, ae aeVar, tl2 tl2Var, cj cjVar, tw2 tw2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ce(aeVar));
        arrayList.add(new zg(cjVar));
        arrayList.add(new j82(r82Var, tw2Var));
        arrayList.add(new vl2(tl2Var));
        arrayList.add(new gz0(lkVar));
        arrayList.add(new sw2(lkVar, r82Var));
        arrayList.add(new h03(o03Var));
        return arrayList;
    }
}
