package defpackage;

import com.tuyafeng.wormhole.LegacyBackupFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class vl2 implements hc0 {
    public final tl2 a;

    public vl2(tl2 tl2Var) {
        this.a = tl2Var;
    }

    @Override // defpackage.hc0
    public String a() {
        StringBuilder sb = new StringBuilder();
        try {
            List listP = this.a.p();
            Collections.reverse(listP);
            Iterator it = listP.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectC = c((tq2) it.next());
                if (jSONObjectC != null) {
                    sb.append(jSONObjectC);
                    sb.append("\n");
                }
            }
            return LegacyBackupFormat.a.i(sb.toString().trim());
        } catch (Exception e) {
            he3.e(e);
            return "";
        }
    }

    @Override // defpackage.hc0
    public boolean b(String str) {
        if (ic0.c(str)) {
            return false;
        }
        try {
            List listO = LegacyBackupFormat.a.o(str);
            if (listO == null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listO.iterator();
            boolean z = false;
            while (it.hasNext()) {
                JSONObject jSONObject = new JSONObject((Map) it.next());
                if (jSONObject.has("codeV2")) {
                    il2 il2VarD = d(jSONObject);
                    if (il2VarD != null) {
                        arrayList2.add(il2VarD);
                    }
                } else {
                    if (!z && jSONObject.has("code")) {
                        z = true;
                    }
                    if (z) {
                        v2 v2VarL = v2.l(jSONObject);
                        if (v2VarL.j()) {
                            arrayList.add(v2VarL);
                        }
                    } else {
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            v2 v2Var = new v2();
                            v2Var.u(itKeys.next());
                            v2Var.n((String) jSONObject.get(v2Var.h()));
                            arrayList.add(v2Var);
                        }
                    }
                }
            }
            List listB = zq2.b(arrayList);
            if (listB != null) {
                arrayList2.addAll(listB);
            }
            if (arrayList2.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    il2 il2Var = (il2) obj;
                    il2Var.c().l(jCurrentTimeMillis);
                    il2Var.c().s(jCurrentTimeMillis);
                    jCurrentTimeMillis += 8;
                }
                zq2.a(this.a, arrayList2);
                tl2 tl2Var = this.a;
                Objects.requireNonNull(tl2Var);
                l7.b(new ul2(tl2Var));
            }
            return true;
        } catch (Exception e) {
            he3.e(e);
            return false;
        }
    }

    public final JSONObject c(tq2 tq2Var) {
        if (tq2Var == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("scriptId", this.a.A(tq2Var.e()));
            jSONObject.put("enabled", tq2Var.j());
            jSONObject.put("url", tq2Var.b());
            jSONObject.put("codeV2", this.a.e(tq2Var.e()));
            return jSONObject;
        } catch (Exception e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public final il2 d(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return null;
        }
        boolean zOptBoolean = jSONObject.optBoolean("enabled");
        String strOptString = jSONObject.optString("url");
        String strOptString2 = jSONObject.optString("codeV2");
        String strOptString3 = jSONObject.optString("scriptId");
        il2 il2VarE = il2.e(strOptString2, strOptString);
        if (il2VarE != null) {
            if (strOptString3 != null && !strOptString3.isEmpty()) {
                il2VarE.a().A(strOptString3);
            }
            il2VarE.f(zOptBoolean);
        }
        return il2VarE;
    }

    @Override // defpackage.hc0
    public String getKey() {
        return "other";
    }
}
