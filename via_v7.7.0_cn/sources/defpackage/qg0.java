package defpackage;

import android.text.TextUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class qg0 implements fx2 {
    public final String a;
    public final pe1 b;
    public final np1 c;

    public qg0(String str, pe1 pe1Var, np1 np1Var) {
        if (str == null) {
            py1.a("url must not be null.");
            throw null;
        }
        this.c = np1Var;
        this.b = pe1Var;
        this.a = str;
    }

    @Override // defpackage.fx2
    public JSONObject a(ax2 ax2Var, boolean z) {
        if (!z) {
            throw new RuntimeException("An invalid data collection token was used.");
        }
        try {
            Map mapF = f(ax2Var);
            ke1 ke1VarB = b(d(mapF), ax2Var);
            this.c.b("Requesting settings from " + this.a);
            this.c.i("Settings query params were: " + mapF);
            return g(ke1VarB.c());
        } catch (IOException e) {
            this.c.e("Settings request failed.", e);
            return null;
        }
    }

    public final ke1 b(ke1 ke1Var, ax2 ax2Var) {
        c(ke1Var, "X-CRASHLYTICS-GOOGLE-APP-ID", ax2Var.a);
        c(ke1Var, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        c(ke1Var, "X-CRASHLYTICS-API-CLIENT-VERSION", k80.i());
        c(ke1Var, "Accept", "application/json");
        c(ke1Var, "X-CRASHLYTICS-DEVICE-MODEL", ax2Var.b);
        c(ke1Var, "X-CRASHLYTICS-OS-BUILD-VERSION", ax2Var.c);
        c(ke1Var, "X-CRASHLYTICS-OS-DISPLAY-VERSION", ax2Var.d);
        c(ke1Var, "X-CRASHLYTICS-INSTALLATION-ID", ax2Var.e.a());
        return ke1Var;
    }

    public final void c(ke1 ke1Var, String str, String str2) {
        if (str2 != null) {
            ke1Var.d(str, str2);
        }
    }

    public ke1 d(Map map) {
        return this.b.a(this.a, map).d("User-Agent", "Crashlytics Android SDK/" + k80.i()).d("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    public final JSONObject e(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            this.c.l("Failed to parse settings JSON from " + this.a, e);
            this.c.k("Settings response " + str);
            return null;
        }
    }

    public final Map f(ax2 ax2Var) {
        HashMap map = new HashMap();
        map.put("build_version", ax2Var.h);
        map.put("display_version", ax2Var.g);
        map.put("source", Integer.toString(ax2Var.i));
        String str = ax2Var.f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    public JSONObject g(re1 re1Var) {
        int iB = re1Var.b();
        this.c.i("Settings response code was: " + iB);
        if (h(iB)) {
            return e(re1Var.a());
        }
        this.c.d("Settings request failed; (status: " + iB + ") from " + this.a);
        return null;
    }

    public boolean h(int i) {
        return i == 200 || i == 201 || i == 202 || i == 203;
    }

    public qg0(String str, pe1 pe1Var) {
        this(str, pe1Var, np1.f());
    }
}
