package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.i;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ke4 extends ge4 {
    public ke4(if4 if4Var) {
        super(if4Var);
    }

    public final ie4 i(String str) {
        rl4.b();
        ie4 ie4Var = null;
        if (this.a.z().B(null, a24.s0)) {
            this.a.d().v().a("sgtm feature flag enabled.");
            d74 d74VarR = this.b.V().R(str);
            if (d74VarR == null) {
                return new ie4(j(str));
            }
            if (d74VarR.Q()) {
                this.a.d().v().a("sgtm upload enabled in manifest.");
                i iVarT = this.b.Z().t(d74VarR.l0());
                if (iVarT != null) {
                    String strM = iVarT.M();
                    if (!TextUtils.isEmpty(strM)) {
                        String strL = iVarT.L();
                        this.a.d().v().c("sgtm configured with upload_url, server_info", strM, true != TextUtils.isEmpty(strL) ? "N" : "Y");
                        if (TextUtils.isEmpty(strL)) {
                            this.a.b();
                            ie4Var = new ie4(strM);
                        } else {
                            HashMap map = new HashMap();
                            map.put("x-google-sgtm-server-info", strL);
                            ie4Var = new ie4(strM, map);
                        }
                    }
                }
            }
            if (ie4Var != null) {
                return ie4Var;
            }
        }
        return new ie4(j(str));
    }

    public final String j(String str) throws Throwable {
        String strW = this.b.Z().w(str);
        if (TextUtils.isEmpty(strW)) {
            return (String) a24.s.a(null);
        }
        Uri uri = Uri.parse((String) a24.s.a(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.authority(strW + "." + uri.getAuthority());
        return builderBuildUpon.build().toString();
    }
}
