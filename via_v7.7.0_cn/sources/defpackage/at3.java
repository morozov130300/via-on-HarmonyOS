package defpackage;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class at3 extends t64 {
    public Boolean b;
    public ws3 c;
    public Boolean d;

    public at3(p54 p54Var) {
        super(p54Var);
        this.c = new ws3() { // from class: ss3
            @Override // defpackage.ws3
            public final String e(String str, String str2) {
                return null;
            }
        };
    }

    public static final long I() {
        return ((Long) a24.f.a(null)).longValue();
    }

    public static final long i() {
        return ((Long) a24.F.a(null)).longValue();
    }

    public final boolean A() {
        Boolean boolT = t("google_analytics_adid_collection_enabled");
        return boolT == null || boolT.booleanValue();
    }

    public final boolean B(String str, y14 y14Var) {
        if (str == null) {
            return ((Boolean) y14Var.a(null)).booleanValue();
        }
        String strE = this.c.e(str, y14Var.b());
        return TextUtils.isEmpty(strE) ? ((Boolean) y14Var.a(null)).booleanValue() : ((Boolean) y14Var.a(Boolean.valueOf("1".equals(strE)))).booleanValue();
    }

    public final boolean C(String str) {
        return "1".equals(this.c.e(str, "gaia_collection_enabled"));
    }

    public final boolean D() {
        Boolean boolT = t("google_analytics_automatic_screen_reporting_enabled");
        return boolT == null || boolT.booleanValue();
    }

    public final boolean E() {
        this.a.b();
        Boolean boolT = t("firebase_analytics_collection_deactivated");
        return boolT != null && boolT.booleanValue();
    }

    public final boolean F(String str) {
        return "1".equals(this.c.e(str, "measurement.event_sampling_enabled"));
    }

    public final boolean G() {
        Boolean boolT = this.b;
        if (boolT == null) {
            boolT = t("app_measurement_lite");
            this.b = boolT;
            if (boolT == null) {
                boolT = Boolean.FALSE;
                this.b = boolT;
            }
        }
        return boolT.booleanValue() || !this.a.s();
    }

    public final boolean H() {
        if (this.d == null) {
            synchronized (this) {
                try {
                    if (this.d == null) {
                        ApplicationInfo applicationInfo = this.a.c().getApplicationInfo();
                        String strA = y82.a();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            boolean z = false;
                            if (str != null && str.equals(strA)) {
                                z = true;
                            }
                            this.d = Boolean.valueOf(z);
                        }
                        if (this.d == null) {
                            this.d = Boolean.TRUE;
                            this.a.d().r().a("My process not in the list of running processes");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.d.booleanValue();
    }

    public final String j(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            c82.h(str3);
            return str3;
        } catch (ClassNotFoundException e) {
            this.a.d().r().b("Could not find SystemProperties class", e);
            return "";
        } catch (IllegalAccessException e2) {
            this.a.d().r().b("Could not access SystemProperties.get()", e2);
            return "";
        } catch (NoSuchMethodException e3) {
            this.a.d().r().b("Could not find SystemProperties.get() method", e3);
            return "";
        } catch (InvocationTargetException e4) {
            this.a.d().r().b("SystemProperties.get() threw an exception", e4);
            return "";
        }
    }

    public final double k(String str, y14 y14Var) {
        if (str == null) {
            return ((Double) y14Var.a(null)).doubleValue();
        }
        String strE = this.c.e(str, y14Var.b());
        if (TextUtils.isEmpty(strE)) {
            return ((Double) y14Var.a(null)).doubleValue();
        }
        try {
            return ((Double) y14Var.a(Double.valueOf(Double.parseDouble(strE)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) y14Var.a(null)).doubleValue();
        }
    }

    public final int l(String str) {
        return p(str, a24.J, 500, 2000);
    }

    public final int m() {
        return this.a.N().X(201500000, true) ? 100 : 25;
    }

    public final int n(String str) {
        return p(str, a24.K, 25, 100);
    }

    public final int o(String str, y14 y14Var) {
        if (str == null) {
            return ((Integer) y14Var.a(null)).intValue();
        }
        String strE = this.c.e(str, y14Var.b());
        if (TextUtils.isEmpty(strE)) {
            return ((Integer) y14Var.a(null)).intValue();
        }
        try {
            return ((Integer) y14Var.a(Integer.valueOf(Integer.parseInt(strE)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) y14Var.a(null)).intValue();
        }
    }

    public final int p(String str, y14 y14Var, int i, int i2) {
        return Math.max(Math.min(o(str, y14Var), i2), i);
    }

    public final long q() {
        this.a.b();
        return 79000L;
    }

    public final long r(String str, y14 y14Var) {
        if (str == null) {
            return ((Long) y14Var.a(null)).longValue();
        }
        String strE = this.c.e(str, y14Var.b());
        if (TextUtils.isEmpty(strE)) {
            return ((Long) y14Var.a(null)).longValue();
        }
        try {
            return ((Long) y14Var.a(Long.valueOf(Long.parseLong(strE)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) y14Var.a(null)).longValue();
        }
    }

    public final Bundle s() {
        try {
            PackageManager packageManager = this.a.c().getPackageManager();
            p54 p54Var = this.a;
            if (packageManager == null) {
                p54Var.d().r().a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoB = lr3.a(p54Var.c()).b(this.a.c().getPackageName(), 128);
            if (applicationInfoB != null) {
                return applicationInfoB.metaData;
            }
            this.a.d().r().a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            this.a.d().r().b("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    public final Boolean t(String str) {
        c82.d(str);
        Bundle bundleS = s();
        if (bundleS == null) {
            this.a.d().r().a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleS.containsKey(str)) {
            return Boolean.valueOf(bundleS.getBoolean(str));
        }
        return null;
    }

    public final String u() {
        return j("debug.firebase.analytics.app", "");
    }

    public final String v() {
        return j("debug.deferred.deeplink", "");
    }

    public final String w() {
        this.a.b();
        return "FA";
    }

    public final String x(String str, y14 y14Var) {
        return str == null ? (String) y14Var.a(null) : (String) y14Var.a(this.c.e(str, y14Var.b()));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0043 A[Catch: NotFoundException -> 0x0048, TRY_LEAVE, TryCatch #0 {NotFoundException -> 0x0048, blocks: (B:11:0x002e, B:14:0x0043), top: B:19:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:19:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final List y(String str) {
        Integer numValueOf;
        String[] stringArray;
        c82.d("analytics.safelisted_events");
        Bundle bundleS = s();
        if (bundleS != null) {
            if (bundleS.containsKey("analytics.safelisted_events")) {
                numValueOf = Integer.valueOf(bundleS.getInt("analytics.safelisted_events"));
            }
            if (numValueOf != null) {
                try {
                    stringArray = this.a.c().getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        return null;
                    }
                    return Arrays.asList(stringArray);
                } catch (Resources.NotFoundException e) {
                    this.a.d().r().b("Failed to load string array from metadata: resource not found", e);
                }
            }
            return null;
        }
        this.a.d().r().a("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf != null) {
            stringArray = this.a.c().getResources().getStringArray(numValueOf.intValue());
            if (stringArray == null) {
                return null;
            }
            return Arrays.asList(stringArray);
        }
        return null;
    }

    public final void z(ws3 ws3Var) {
        this.c = ws3Var;
    }
}
