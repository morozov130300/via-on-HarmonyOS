package defpackage;

import android.content.pm.PackageInfo;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class rp3 {
    public String a;
    public String b;
    public long c;
    public int d;
    public boolean e;

    public rp3(String str, String str2, long j, int i) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = i;
        this.e = Build.VERSION.SDK_INT >= 29;
    }

    public static rp3 a(PackageInfo packageInfo) {
        int i;
        if (packageInfo == null) {
            return new rp3();
        }
        int iIndexOf = packageInfo.versionName.indexOf(46);
        if (iIndexOf > 0) {
            try {
                i = Integer.parseInt(packageInfo.versionName.substring(0, iIndexOf));
            } catch (NumberFormatException e) {
                he3.j(e);
                i = 0;
            }
        } else {
            i = 0;
        }
        return new rp3(packageInfo.packageName, packageInfo.versionName, Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode, i);
    }

    public int b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public long d() {
        return this.c;
    }

    public String e() {
        return this.b;
    }

    public boolean f() {
        String str = this.a;
        return str == null || str.isEmpty();
    }

    public boolean g() {
        return Build.VERSION.SDK_INT >= 29 || this.d >= 76;
    }

    public boolean h() {
        return this.e;
    }

    public String toString() {
        return "WebViewProvider{packageName='" + this.a + "', versionName='" + this.b + "', versionCode=" + this.c + ", majorVersion=" + this.d + ", forceDarkAvailable=" + this.e + '}';
    }

    public rp3() {
        this(null, null, 0L, 0);
    }
}
