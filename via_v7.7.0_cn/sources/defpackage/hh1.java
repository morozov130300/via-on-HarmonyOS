package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class hh1 {
    public String a;

    public static String b(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    public synchronized String a(Context context) {
        String strB;
        try {
            strB = this.a;
            if (strB == null) {
                strB = b(context);
                this.a = strB;
            }
        } catch (Throwable th) {
            throw th;
        }
        return "".equals(strB) ? null : this.a;
    }
}
