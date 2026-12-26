package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ba3 extends lv {
    public final String d;

    public ba3(String str, Bundle bundle) {
        super(bundle);
        this.d = str;
    }

    public static ba3 d(String str, Bundle bundle) {
        if (bundle != null) {
            return new ba3(str, bundle);
        }
        di2.a("bundle == null");
        return null;
    }

    public static ba3 e(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString("URL", str2);
        bundle.putString("TITLE", str3);
        return new ba3(str, bundle);
    }

    public String c() {
        return this.d;
    }
}
