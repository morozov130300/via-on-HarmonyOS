package defpackage;

import android.content.Context;
import android.content.res.Resources;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class hs2 {
    public static int a() {
        return vr2.c.b(h(), !gx.g());
    }

    public static List b() {
        return vr2.c.a(h(), Locale.getDefault().getLanguage(), !gx.g());
    }

    public static vr2 c(int i, String str) {
        return vr2.c.e(i, str, h(), !gx.g());
    }

    public static String d(Context context, int i) {
        if (i <= 0) {
            int i2 = i(i);
            return i2 == 0 ? "" : context.getString(i2);
        }
        rw2 rw2VarD = sg1.f().v().d(i);
        return (rw2VarD == null || rw2VarD.h() != 2) ? "" : rw2VarD.g();
    }

    public static List e(Context context) {
        ArrayList arrayList = new ArrayList();
        Iterator it = b().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            arrayList.add(rw2.i(iIntValue, context.getString(i(iIntValue))));
        }
        arrayList.addAll(sg1.f().v().c(2));
        return arrayList;
    }

    public static int f(int i, int i2) {
        return vr2.c.g(i, i2);
    }

    public static boolean g(int i) {
        return vr2.c.d(i);
    }

    public static String h() {
        return (gx.d() || m6.f()) ? "CN" : Resources.getSystem().getConfiguration().locale.getCountry();
    }

    public static int i(int i) {
        switch (i) {
            case -12:
                return dc2.b8;
            case -11:
                return dc2.Ie;
            case -10:
                return dc2.a4;
            case -9:
                return dc2.Md;
            case -8:
                return dc2.Og;
            case -7:
                return dc2.Pg;
            case -6:
                return dc2.Dd;
            case -5:
                return dc2.c6;
            case -4:
                return dc2.Xc;
            case -3:
                return dc2.m0;
            case -2:
                return dc2.l0;
            case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                return dc2.X5;
            default:
                return 0;
        }
    }
}
