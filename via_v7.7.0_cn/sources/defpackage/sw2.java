package defpackage;

import com.tuyafeng.wormhole.LegacyBackupFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class sw2 implements hc0 {
    public final lk a;
    public final r82 b;

    public sw2(lk lkVar, r82 r82Var) {
        this.a = lkVar;
        this.b = r82Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e A[Catch: Exception -> 0x003d, JSONException -> 0x003f, TryCatch #1 {JSONException -> 0x003f, blocks: (B:6:0x002b, B:8:0x0036, B:19:0x004e, B:20:0x0053, B:15:0x0041, B:17:0x0048), top: B:29:0x002b, outer: #0 }] */
    @Override // defpackage.hc0
    public String a() {
        try {
            int iH0 = this.b.h0();
            int iH1 = this.b.h0();
            List<rw2> listE = this.a.v().e();
            JSONArray jSONArray = new JSONArray();
            for (rw2 rw2Var : listE) {
                try {
                    JSONObject jSONObjectW = rw2Var.w();
                    if (rw2Var.h() == 1 && iH0 == rw2Var.d()) {
                        jSONObjectW.put("selected", true);
                    } else if (rw2Var.h() == 2 && iH1 == rw2Var.d()) {
                        jSONObjectW.put("selected", true);
                    }
                    jSONArray.put(jSONObjectW);
                } catch (JSONException e) {
                    he3.j(e);
                }
            }
            return LegacyBackupFormat.a.i(jSONArray.toString());
        } catch (Exception e2) {
            he3.j(e2);
            return "";
        }
    }

    @Override // defpackage.hc0
    public boolean b(String str) {
        rw2 rw2VarF;
        if (ic0.c(str)) {
            return false;
        }
        try {
            List listP = LegacyBackupFormat.a.p(str);
            if (listP == null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int iQ = this.b.Q();
            Iterator it = listP.iterator();
            String strA = null;
            while (it.hasNext()) {
                JSONObject jSONObject = new JSONObject((Map) it.next());
                rw2 rw2VarN = rw2.n(jSONObject);
                if (rw2VarN != null) {
                    arrayList.add(rw2VarN);
                    if (rw2VarN.h() == 1 && rw2VarN.d() == iQ) {
                        strA = rw2VarN.a();
                    }
                    if (jSONObject.optBoolean("selected", false)) {
                        arrayList2.add(rw2VarN);
                    }
                }
            }
            boolean zH = !arrayList.isEmpty() ? this.a.v().h(arrayList) : false;
            oh0.d().a();
            if (strA != null && (rw2VarF = this.a.v().f(strA, 1)) != null) {
                this.b.w2(rw2VarF.d());
            }
            if (!arrayList2.isEmpty()) {
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    rw2 rw2Var = (rw2) obj;
                    rw2 rw2VarF2 = this.a.v().f(rw2Var.a(), rw2Var.h());
                    if (rw2VarF2 != null) {
                        if (rw2VarF2.h() == 1) {
                            this.b.D(rw2VarF2.d());
                        } else if (rw2VarF2.h() == 2) {
                            this.b.r(rw2VarF2.d());
                        }
                    }
                }
            }
            return zH;
        } catch (Exception e) {
            he3.j(e);
            return false;
        }
    }

    @Override // defpackage.hc0
    public String getKey() {
        return "kvdata";
    }
}
