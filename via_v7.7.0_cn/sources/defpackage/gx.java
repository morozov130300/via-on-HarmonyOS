package defpackage;

import android.content.Context;
import mark.via.BrowserApp;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class gx {
    public static String a() {
        return BrowserApp.f();
    }

    public static String b(Context context) {
        String strB = fx.b(context.getApplicationContext());
        return strB == null ? "unknown" : strB;
    }

    public static boolean c() {
        return false;
    }

    public static boolean d() {
        return true;
    }

    public static boolean e() {
        return "coolapk".equals(a());
    }

    public static boolean f() {
        return false;
    }

    public static boolean g() {
        return "huawei".equals(a());
    }
}
