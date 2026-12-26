package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class dj0 {
    public static Boolean a;
    public static Boolean b;
    public static Boolean c;

    public static boolean a() {
        int i = qa1.a;
        return "user".equals(Build.TYPE);
    }

    public static boolean b(Context context) {
        PackageManager packageManager = context.getPackageManager();
        Boolean boolValueOf = a;
        if (boolValueOf == null) {
            boolean z = false;
            if (v62.d() && packageManager.hasSystemFeature("android.hardware.type.watch")) {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
            a = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    public static boolean c(Context context) {
        if (b(context) && !v62.f()) {
            return true;
        }
        if (d(context)) {
            return !v62.g() || v62.i();
        }
        return false;
    }

    public static boolean d(Context context) {
        Boolean boolValueOf = b;
        if (boolValueOf == null) {
            boolean z = false;
            if (v62.e() && context.getPackageManager().hasSystemFeature("cn.google")) {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
            b = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    public static boolean e(Context context) {
        Boolean boolValueOf = c;
        if (boolValueOf == null) {
            boolean z = true;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
            c = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
