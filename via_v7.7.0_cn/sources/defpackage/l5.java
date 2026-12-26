package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class l5 {
    public final String a;
    public final String b;
    public final List c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final bj0 h;

    public l5(String str, String str2, List list, String str3, String str4, String str5, String str6, bj0 bj0Var) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = bj0Var;
    }

    public static l5 a(Context context, if1 if1Var, String str, String str2, List list, bj0 bj0Var) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String strG = if1Var.g();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String string = Integer.toString(packageInfo.versionCode);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new l5(str, str2, list, strG, packageName, string, str3, bj0Var);
    }
}
