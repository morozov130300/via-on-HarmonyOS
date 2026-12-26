package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class u74 {
    public final yy2 a;

    public u74(yy2 yy2Var) {
        this.a = yy2Var;
    }

    public final String a(Uri uri, String str, String str2, String str3) {
        yy2 yy2Var;
        if (uri != null) {
            yy2Var = (yy2) this.a.get(uri.toString());
        } else {
            yy2Var = null;
        }
        if (yy2Var == null) {
            return null;
        }
        return (String) yy2Var.get("".concat(str3));
    }
}
