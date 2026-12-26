package defpackage;

import com.tuyafeng.wormhole.LegacyBackupFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ce implements hc0 {
    public final ae a;

    public ce(ae aeVar) {
        this.a = aeVar;
    }

    @Override // defpackage.hc0
    public String a() {
        if (this.a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.a.g().iterator();
        while (it.hasNext()) {
            String strG = ((c21) it.next()).g();
            if (strG != null && !strG.isEmpty()) {
                arrayList.add(strG);
            }
        }
        return LegacyBackupFormat.a.u(this.a.d(), arrayList);
    }

    @Override // defpackage.hc0
    public boolean b(String str) {
        el1 el1VarN;
        if (str == null || (el1VarN = LegacyBackupFormat.a.n(str)) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = el1VarN.b().iterator();
        while (it.hasNext()) {
            c21 c21VarB = c21.b(new JSONObject((Map) it.next()));
            if (c21VarB != null) {
                arrayList.add(c21VarB);
            }
        }
        return this.a.p(el1VarN.a(), arrayList);
    }

    @Override // defpackage.hc0
    public String getKey() {
        return "adrules";
    }
}
