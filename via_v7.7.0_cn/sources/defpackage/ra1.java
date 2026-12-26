package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ra1 {
    public static ra1 c;
    public final Context a;
    public volatile String b;

    public ra1(Context context) {
        this.a = context.getApplicationContext();
    }

    public static ra1 a(Context context) {
        ra1 ra1Var;
        c82.h(context);
        synchronized (ra1.class) {
            try {
                ra1Var = c;
                if (ra1Var == null) {
                    gh4.d(context);
                    ra1Var = new ra1(context);
                    c = ra1Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ra1Var;
    }

    public static final fb4 d(PackageInfo packageInfo, fb4... fb4VarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null) {
            return null;
        }
        if (signatureArr.length != 1) {
            Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
            return null;
        }
        zc4 zc4Var = new zc4(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < fb4VarArr.length; i++) {
            if (fb4VarArr[i].equals(zc4Var)) {
                return fb4VarArr[i];
            }
        }
        return null;
    }

    public static final boolean e(PackageInfo packageInfo, boolean z) {
        if (z && packageInfo != null && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
        }
        if (packageInfo != null && packageInfo.signatures != null) {
            if ((z ? d(packageInfo, jg4.a) : d(packageInfo, jg4.a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    public boolean b(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (e(packageInfo, false)) {
            return true;
        }
        if (e(packageInfo, true)) {
            if (qa1.b(this.a)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    public boolean c(int i) {
        cn4 cn4VarC;
        String[] packagesForUid = this.a.getPackageManager().getPackagesForUid(i);
        if (packagesForUid == null || (packagesForUid.length) == 0) {
            cn4VarC = cn4.c("no pkgs");
        } else {
            cn4VarC = null;
            for (String str : packagesForUid) {
                cn4VarC = f(str, false, false);
                if (!cn4VarC.a) {
                }
            }
            c82.h(cn4VarC);
        }
        cn4VarC.e();
        return cn4VarC.a;
    }

    public final cn4 f(String str, boolean z, boolean z2) {
        cn4 cn4VarC;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return cn4.c("null pkg");
        }
        if (str.equals(this.b)) {
            return cn4.b();
        }
        boolean zE = gh4.e();
        Context context = this.a;
        if (zE) {
            cn4VarC = gh4.b(str, qa1.b(context), false, false);
        } else {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 64);
                boolean zB = qa1.b(this.a);
                if (packageInfo == null) {
                    cn4VarC = cn4.c("null pkg");
                } else {
                    Signature[] signatureArr = packageInfo.signatures;
                    if (signatureArr == null || signatureArr.length != 1) {
                        cn4VarC = cn4.c("single cert required");
                    } else {
                        zc4 zc4Var = new zc4(packageInfo.signatures[0].toByteArray());
                        String str2 = packageInfo.packageName;
                        cn4 cn4VarA = gh4.a(str2, zc4Var, zB, false);
                        cn4VarC = (!cn4VarA.a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !gh4.a(str2, zc4Var, false, true).a) ? cn4VarA : cn4.c("debuggable release cert app rejected");
                    }
                }
            } catch (PackageManager.NameNotFoundException e) {
                return cn4.d("no pkg ".concat(str), e);
            }
        }
        if (cn4VarC.a) {
            this.b = str;
        }
        return cn4VarC;
    }
}
