package defpackage;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class wj implements r3, yj {
    public xj a;

    public static String b(String str, Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // defpackage.yj
    public void a(xj xjVar) {
        this.a = xjVar;
        np1.f().b("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // defpackage.r3
    public void onEvent(String str, Bundle bundle) {
        xj xjVar = this.a;
        if (xjVar != null) {
            try {
                xjVar.a("$A$:" + b(str, bundle));
            } catch (JSONException unused) {
                np1.f().k("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }
}
