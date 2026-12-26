package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class f30 {
    public static d30 a(Bundle bundle) {
        if (bundle == null || bundle.isEmpty() || bundle.getInt("a_type") != 1) {
            return null;
        }
        v70 v70Var = new v70();
        v70Var.e(bundle.getString("w_title"));
        v70Var.f(bundle.getString("w_url"));
        v70Var.d(bundle.getString("w_content"));
        return v70Var;
    }

    public static Bundle b(d30 d30Var) {
        if (d30Var == null || !(d30Var instanceof v70)) {
            return null;
        }
        v70 v70Var = (v70) d30Var;
        Bundle bundle = new Bundle();
        bundle.putInt("a_type", 1);
        bundle.putString("w_title", v70Var.getTitle());
        bundle.putString("w_url", v70Var.c());
        bundle.putString("w_content", v70Var.b());
        return bundle;
    }
}
