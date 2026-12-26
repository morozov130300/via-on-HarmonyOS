package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class n84 {
    public static final w6 a = new w6();

    public static synchronized Uri a(String str) {
        w6 w6Var = a;
        Uri uri = (Uri) w6Var.get("com.google.android.gms.measurement");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
        w6Var.put("com.google.android.gms.measurement", uri2);
        return uri2;
    }
}
