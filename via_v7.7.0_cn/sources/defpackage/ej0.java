package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ej0 {
    public static final SparseArray a = new SparseArray();
    public static final int b = Build.VERSION.SDK_INT;
    public static boolean c = false;

    public static String a() {
        SparseArray sparseArray = a;
        String str = (String) sparseArray.get(1);
        if (str != null) {
            return str;
        }
        String str2 = Build.BRAND;
        sparseArray.put(1, str2);
        return str2;
    }

    public static String b() {
        SparseArray sparseArray = a;
        String str = (String) sparseArray.get(7);
        if (str != null) {
            return str;
        }
        String str2 = Build.MANUFACTURER;
        sparseArray.put(7, str2);
        return str2;
    }

    public static String c() {
        SparseArray sparseArray = a;
        String str = (String) sparseArray.get(2);
        if (str != null) {
            return str;
        }
        String str2 = Build.MODEL;
        sparseArray.put(2, str2);
        return str2;
    }

    public static String d() {
        SparseArray sparseArray = a;
        String str = (String) sparseArray.get(3);
        if (str != null) {
            return str;
        }
        String str2 = Build.PRODUCT;
        sparseArray.put(3, str2);
        return str2;
    }

    public static String e() {
        SparseArray sparseArray = a;
        String str = (String) sparseArray.get(4);
        if (str != null) {
            return str;
        }
        String strJoin = TextUtils.join(" ", Build.SUPPORTED_ABIS);
        sparseArray.put(4, strJoin);
        return strJoin;
    }

    public static String f() {
        SparseArray sparseArray = a;
        String str = (String) sparseArray.get(5);
        if (str != null) {
            return str;
        }
        String str2 = Build.VERSION.RELEASE;
        sparseArray.put(5, str2);
        return str2;
    }

    public static boolean g(Context context) {
        PackageManager packageManager;
        if (context == null || (packageManager = context.getPackageManager()) == null) {
            return true;
        }
        return packageManager.hasSystemFeature("android.hardware.camera.any");
    }

    public static boolean h(Context context) {
        PackageManager packageManager;
        if (context == null || (packageManager = context.getPackageManager()) == null) {
            return true;
        }
        return packageManager.hasSystemFeature("android.hardware.camera.flash");
    }

    public static boolean i(String str) {
        return str.equalsIgnoreCase(a()) || str.equalsIgnoreCase(b());
    }

    public static boolean j() {
        return i("HUAWEI") || i("HONOR");
    }

    public static boolean k() {
        return c;
    }

    public static boolean l() {
        return i("OPPO") || i("OnePlus") || i("realme");
    }

    public static void m(boolean z) {
        c = z;
    }
}
