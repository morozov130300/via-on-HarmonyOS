package defpackage;

import com.tuyafeng.wormhole.LegacyBackupFormat;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class h03 implements hc0 {
    public final o03 a;

    public h03(o03 o03Var) {
        this.a = o03Var;
    }

    @Override // defpackage.hc0
    public String a() {
        try {
            Map mapI = this.a.i();
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : mapI.entrySet()) {
                if (entry.getKey() != null && !((String) entry.getKey()).isEmpty()) {
                    jSONObject.put((String) entry.getKey(), q03.l((g03) entry.getValue()));
                }
            }
            return LegacyBackupFormat.a.i(jSONObject.toString());
        } catch (Exception e) {
            he3.e(e);
            return null;
        }
    }

    @Override // defpackage.hc0
    public boolean b(String str) {
        if (ic0.c(str)) {
            return false;
        }
        try {
            Map mapM = LegacyBackupFormat.a.m(str);
            if (mapM == null) {
                return false;
            }
            HashMap map = new HashMap();
            for (Map.Entry entry : mapM.entrySet()) {
                Object value = entry.getValue();
                map.put((String) entry.getKey(), q03.j(value instanceof Map ? new JSONObject((Map) value) : null));
            }
            return this.a.a(map);
        } catch (Exception e) {
            he3.e(e);
            return false;
        }
    }

    @Override // defpackage.hc0
    public String getKey() {
        return "conf";
    }
}
