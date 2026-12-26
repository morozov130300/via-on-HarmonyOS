package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class bo3 {
    public static ao3 a(Bundle bundle) {
        if (bundle == null || bundle.isEmpty()) {
            return null;
        }
        return new ao3(bundle.getString("URL", ""), bundle.getString("USERNAME", ""), bundle.getString("PASSWORD", ""), bundle.getBoolean("DIGEST_AUTH", false), bundle.getBoolean("TRUST_SELF_SIGNED"), bundle.getString("PATH", ""));
    }

    public static Bundle b(ao3 ao3Var) {
        if (ao3Var == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("URL", ao3Var.c());
        bundle.putString("USERNAME", ao3Var.f());
        bundle.putString("PASSWORD", ao3Var.d());
        bundle.putBoolean("DIGEST_AUTH", ao3Var.g());
        bundle.putBoolean("TRUST_SELF_SIGNED", ao3Var.h());
        bundle.putString("PATH", ao3Var.e());
        return bundle;
    }
}
