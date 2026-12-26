package defpackage;

import com.tuyafeng.wormhole.LegacyBackupFormat;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class j82 implements hc0 {
    public final r82 a;
    public final tw2 b;

    public j82(r82 r82Var, tw2 tw2Var) {
        this.a = r82Var;
        this.b = tw2Var;
    }

    public static void d(r82 r82Var, JSONObject jSONObject) {
        try {
            if (jSONObject.opt("sharedWebFlags") instanceof Number) {
                jSONObject.put("webflag", sa.a.b(jSONObject.optInt("webflag", r82Var.f2().a()), jSONObject.getInt("sharedWebFlags"), 25208955));
            }
            if (jSONObject.opt("sharedAppFlags") instanceof Number) {
                jSONObject.put("appflag", sa.a.b(jSONObject.optInt("appflag", r82Var.u().a()), jSONObject.getInt("sharedAppFlags"), 42082));
            }
            if (jSONObject.opt("sharedSuggestions") instanceof Number) {
                jSONObject.put("searchsuggestion", sa.a.b(jSONObject.optInt("searchsuggestion", r82Var.O1()), jSONObject.getInt("sharedSuggestions"), 63));
            }
        } catch (JSONException e) {
            he3.j(e);
        }
        r82Var.c1(jSONObject);
    }

    @Override // defpackage.hc0
    public String a() {
        try {
            return LegacyBackupFormat.a.i(this.a.r0().toString());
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
            Map mapM = LegacyBackupFormat.a.m(str);
            if (mapM == null) {
                return false;
            }
            JSONObject jSONObject = new JSONObject(mapM);
            if (this.b != null) {
                c(jSONObject, "search2", "searchurl", 2);
                c(jSONObject, "uachoice", "uastring", 1);
                c(jSONObject, "duachoice", "duastring", 1);
            }
            d(this.a, jSONObject);
            xh3.e().j(true).k(true);
            return true;
        } catch (Exception e) {
            he3.e(e);
            return false;
        }
    }

    public final void c(JSONObject jSONObject, String str, String str2, int i) throws JSONException {
        int iB;
        if (jSONObject.optInt(str) <= 0) {
            return;
        }
        Object objOpt = jSONObject.opt(str2);
        if (objOpt instanceof String) {
            String str3 = (String) objOpt;
            if (!str3.isEmpty()) {
                rw2 rw2VarF = this.b.f(str3, i);
                if (rw2VarF != null) {
                    iB = rw2VarF.d();
                } else {
                    iB = this.b.b(i == 2 ? rw2.k(str3, str3) : rw2.m(str3, str3));
                }
                if (iB <= 0) {
                    throw new JSONException("Could not restore custom choice");
                }
                jSONObject.put(str, iB);
                return;
            }
        }
        jSONObject.remove(str);
        jSONObject.remove(str2);
    }

    @Override // defpackage.hc0
    public String getKey() {
        return "settings";
    }
}
