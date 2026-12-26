package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzha;
import com.google.android.gms.measurement.internal.zzq;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class h24 extends l34 {
    public String c;
    public String d;
    public int e;
    public String f;
    public String g;
    public long h;
    public final long i;
    public List j;
    public String k;
    public int l;
    public String m;
    public String n;
    public String o;
    public long p;
    public String q;

    public h24(p54 p54Var, long j) {
        super(p54Var);
        this.p = 0L;
        this.q = null;
        this.i = j;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:37:0x0100  */
    /* JADX WARN: Code duplicated, block: B:38:0x0110  */
    /* JADX WARN: Code duplicated, block: B:39:0x0120  */
    /* JADX WARN: Code duplicated, block: B:40:0x0130  */
    /* JADX WARN: Code duplicated, block: B:41:0x0140  */
    /* JADX WARN: Code duplicated, block: B:42:0x0150  */
    /* JADX WARN: Code duplicated, block: B:45:0x016a  */
    /* JADX WARN: Code duplicated, block: B:48:0x018a  */
    /* JADX WARN: Code duplicated, block: B:49:0x018b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0194 A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0172, B:50:0x018c, B:52:0x0194, B:56:0x01b2, B:55:0x01ae, B:60:0x01bf, B:62:0x01d5, B:64:0x01da, B:63:0x01d8), top: B:91:0x0172 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ae A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0172, B:50:0x018c, B:52:0x0194, B:56:0x01b2, B:55:0x01ae, B:60:0x01bf, B:62:0x01d5, B:64:0x01da, B:63:0x01d8), top: B:91:0x0172 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01bf A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0172, B:50:0x018c, B:52:0x0194, B:56:0x01b2, B:55:0x01ae, B:60:0x01bf, B:62:0x01d5, B:64:0x01da, B:63:0x01d8), top: B:91:0x0172 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01d5 A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0172, B:50:0x018c, B:52:0x0194, B:56:0x01b2, B:55:0x01ae, B:60:0x01bf, B:62:0x01d5, B:64:0x01da, B:63:0x01d8), top: B:91:0x0172 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01d8 A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0172, B:50:0x018c, B:52:0x0194, B:56:0x01b2, B:55:0x01ae, B:60:0x01bf, B:62:0x01d5, B:64:0x01da, B:63:0x01d8), top: B:91:0x0172 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0208  */
    /* JADX WARN: Code duplicated, block: B:72:0x020e  */
    /* JADX WARN: Code duplicated, block: B:73:0x021e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0228  */
    /* JADX WARN: Code duplicated, block: B:79:0x023d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0241  */
    /* JADX WARN: Code duplicated, block: B:83:0x024e  */
    /* JADX WARN: Code duplicated, block: B:93:0x023d A[SYNTHETIC] */
    @Override // defpackage.l34
    public final void l() {
        String str;
        String string;
        boolean z;
        int iX;
        List listY;
        Iterator it;
        String strB;
        String str2;
        Context contextC;
        String strR;
        String packageName = this.a.c().getPackageName();
        PackageManager packageManager = this.a.c().getPackageManager();
        int i = Integer.MIN_VALUE;
        String str3 = "";
        String str4 = "Unknown";
        String installerPackageName = "unknown";
        try {
            if (packageManager != null) {
                try {
                    installerPackageName = packageManager.getInstallerPackageName(packageName);
                } catch (IllegalArgumentException unused) {
                    this.a.d().r().b("Error retrieving app installer package name. appId", w24.z(packageName));
                }
                if (installerPackageName == null) {
                    installerPackageName = "manual_install";
                } else if ("com.android.vending".equals(installerPackageName)) {
                    installerPackageName = "";
                }
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo(this.a.c().getPackageName(), 0);
                    if (packageInfo != null) {
                        CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                        string = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : "Unknown";
                        try {
                            str4 = packageInfo.versionName;
                            i = packageInfo.versionCode;
                        } catch (PackageManager.NameNotFoundException unused2) {
                            str = str4;
                            str4 = string;
                            this.a.d().r().c("Error retrieving package info. appId, appName", w24.z(packageName), str4);
                            string = str4;
                            str4 = str;
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused3) {
                    str = "Unknown";
                }
                this.c = packageName;
                this.f = installerPackageName;
                this.d = str4;
                this.e = i;
                this.g = string;
                this.h = 0L;
                if (TextUtils.isEmpty(this.a.O()) && "am".equals(this.a.P())) {
                    z = true;
                } else {
                    z = false;
                }
                iX = this.a.x();
                switch (iX) {
                    case 0:
                        this.a.d().v().a("App measurement collection enabled");
                        break;
                    case 1:
                        this.a.d().u().a("App measurement deactivated via the manifest");
                        break;
                    case 2:
                        this.a.d().v().a("App measurement deactivated via the init parameters");
                        break;
                    case 3:
                        this.a.d().u().a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                        break;
                    case 4:
                        this.a.d().u().a("App measurement disabled via the manifest");
                        break;
                    case 5:
                        this.a.d().v().a("App measurement disabled via the init parameters");
                        break;
                    case 6:
                        this.a.d().x().a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                        break;
                    case 7:
                        this.a.d().u().a("App measurement disabled via the global data collection setting");
                        break;
                    default:
                        this.a.d().u().a("App measurement disabled due to denied storage consent");
                        break;
                }
                this.m = "";
                this.n = "";
                this.a.b();
                if (z) {
                    this.n = this.a.O();
                }
                strB = na4.b(this.a.c(), "google_app_id", this.a.R());
                if (TextUtils.isEmpty(strB)) {
                    str3 = strB;
                }
                this.m = str3;
                if (!TextUtils.isEmpty(strB)) {
                    contextC = this.a.c();
                    strR = this.a.R();
                    c82.h(contextC);
                    Resources resources = contextC.getResources();
                    if (!TextUtils.isEmpty(strR)) {
                        strR = x44.a(contextC);
                    }
                    this.n = x44.b("admob_app_id", resources, strR);
                }
                if (iX == 0) {
                    t24 t24VarV = this.a.d().v();
                    String str5 = this.c;
                    if (TextUtils.isEmpty(this.m)) {
                        str2 = this.n;
                    } else {
                        str2 = this.m;
                    }
                    t24VarV.c("App measurement enabled for app package, google app id", str5, str2);
                }
                this.j = null;
                this.a.b();
                listY = this.a.z().y("analytics.safelisted_events");
                if (listY != null) {
                    this.j = listY;
                } else if (listY.isEmpty()) {
                    this.a.d().x().a("Safelisted event list is empty. Ignoring");
                } else {
                    it = listY.iterator();
                    do {
                        if (it.hasNext()) {
                            this.j = listY;
                        }
                    } while (this.a.N().R("safelisted event", (String) it.next()));
                }
                if (packageManager != null) {
                    this.l = lh1.a(this.a.c()) ? 1 : 0;
                } else {
                    this.l = 0;
                }
            }
            this.a.d().r().b("PackageManager is null, app identity information might be inaccurate. appId", w24.z(packageName));
            strB = na4.b(this.a.c(), "google_app_id", this.a.R());
            if (TextUtils.isEmpty(strB)) {
                str3 = strB;
            }
            this.m = str3;
            if (!TextUtils.isEmpty(strB)) {
                contextC = this.a.c();
                strR = this.a.R();
                c82.h(contextC);
                Resources resources2 = contextC.getResources();
                if (!TextUtils.isEmpty(strR)) {
                    strR = x44.a(contextC);
                }
                this.n = x44.b("admob_app_id", resources2, strR);
            }
            if (iX == 0) {
                t24 t24VarV2 = this.a.d().v();
                String str6 = this.c;
                if (TextUtils.isEmpty(this.m)) {
                    str2 = this.n;
                } else {
                    str2 = this.m;
                }
                t24VarV2.c("App measurement enabled for app package, google app id", str6, str2);
            }
        } catch (IllegalStateException e) {
            this.a.d().r().c("Fetching Google App Id failed with exception. appId", w24.z(packageName), e);
        }
        string = "Unknown";
        this.c = packageName;
        this.f = installerPackageName;
        this.d = str4;
        this.e = i;
        this.g = string;
        this.h = 0L;
        if (TextUtils.isEmpty(this.a.O())) {
            z = false;
        } else {
            z = false;
        }
        iX = this.a.x();
        switch (iX) {
            case 0:
                this.a.d().v().a("App measurement collection enabled");
                break;
            case 1:
                this.a.d().u().a("App measurement deactivated via the manifest");
                break;
            case 2:
                this.a.d().v().a("App measurement deactivated via the init parameters");
                break;
            case 3:
                this.a.d().u().a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                break;
            case 4:
                this.a.d().u().a("App measurement disabled via the manifest");
                break;
            case 5:
                this.a.d().v().a("App measurement disabled via the init parameters");
                break;
            case 6:
                this.a.d().x().a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                break;
            case 7:
                this.a.d().u().a("App measurement disabled via the global data collection setting");
                break;
            default:
                this.a.d().u().a("App measurement disabled due to denied storage consent");
                break;
        }
        this.m = "";
        this.n = "";
        this.a.b();
        if (z) {
            this.n = this.a.O();
        }
        this.j = null;
        this.a.b();
        listY = this.a.z().y("analytics.safelisted_events");
        if (listY != null) {
            this.j = listY;
        } else if (listY.isEmpty()) {
            this.a.d().x().a("Safelisted event list is empty. Ignoring");
        } else {
            it = listY.iterator();
            do {
                if (it.hasNext()) {
                    this.j = listY;
                }
            } while (this.a.N().R("safelisted event", (String) it.next()));
        }
        if (packageManager != null) {
            this.l = lh1.a(this.a.c()) ? 1 : 0;
        } else {
            this.l = 0;
        }
    }

    @Override // defpackage.l34
    public final boolean n() {
        return true;
    }

    public final int o() {
        i();
        return this.l;
    }

    public final int p() {
        i();
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x02be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0198  */
    /* JADX WARN: Code duplicated, block: B:52:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:54:0x01db  */
    /* JADX WARN: Code duplicated, block: B:57:0x0200  */
    /* JADX WARN: Code duplicated, block: B:60:0x0222  */
    /* JADX WARN: Code duplicated, block: B:63:0x022c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0252  */
    /* JADX WARN: Code duplicated, block: B:75:0x0269  */
    /* JADX WARN: Code duplicated, block: B:78:0x028a  */
    /* JADX WARN: Code duplicated, block: B:79:0x028d  */
    /* JADX WARN: Code duplicated, block: B:82:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:89:0x02cf A[Catch: NameNotFoundException -> 0x02d4, TRY_LEAVE, TryCatch #3 {NameNotFoundException -> 0x02d4, blocks: (B:87:0x02c9, B:89:0x02cf), top: B:104:0x02c9 }] */
    public final zzq q(String str) {
        boolean z;
        long jA;
        long jMin;
        Boolean boolT;
        Boolean boolValueOf;
        String strQ;
        String str2;
        Boolean boolT2;
        boolean zBooleanValue;
        sf4 sf4VarN;
        String strS;
        int i;
        ApplicationInfo applicationInfoB;
        h();
        String strS2 = s();
        String strT = t();
        i();
        String str3 = this.d;
        i();
        long j = this.e;
        i();
        c82.h(this.f);
        String str4 = this.f;
        this.a.z().q();
        i();
        h();
        long j2 = this.h;
        if (j2 == 0) {
            sf4 sf4VarN2 = this.a.N();
            Context contextC = this.a.c();
            String packageName = this.a.c().getPackageName();
            sf4VarN2.h();
            c82.h(contextC);
            c82.d(packageName);
            PackageManager packageManager = contextC.getPackageManager();
            MessageDigest messageDigestT = sf4.t();
            long jS0 = -1;
            if (messageDigestT == null) {
                sf4VarN2.a.d().r().a("Could not get MD5 instance");
            } else {
                if (packageManager != null) {
                    try {
                        if (sf4VarN2.W(contextC, packageName)) {
                            jS0 = 0;
                        } else {
                            Signature[] signatureArr = lr3.a(contextC).c(sf4VarN2.a.c().getPackageName(), 64).signatures;
                            if (signatureArr == null || signatureArr.length <= 0) {
                                sf4VarN2.a.d().w().a("Could not get signatures");
                            } else {
                                jS0 = sf4.s0(messageDigestT.digest(signatureArr[0].toByteArray()));
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        sf4VarN2.a.d().r().b("Package name not found", e);
                        j2 = 0;
                    }
                }
                j2 = 0;
                this.h = j2;
            }
            j2 = jS0;
            this.h = j2;
        }
        boolean zO = this.a.o();
        boolean z2 = !this.a.F().q;
        h();
        long j3 = 0;
        String str5 = null;
        if (this.a.o()) {
            xl4.b();
            boolean zB = this.a.z().B(null, a24.e0);
            p54 p54Var = this.a;
            if (zB) {
                p54Var.d().v().a("Disabled IID for tests.");
            } else {
                try {
                    Class<?> clsLoadClass = p54Var.c().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                    if (clsLoadClass != null) {
                        try {
                            z = z2;
                            try {
                                str5 = null;
                                Object objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, this.a.c());
                                if (objInvoke != null) {
                                    try {
                                        str5 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                                    } catch (Exception unused) {
                                        this.a.d().x().a("Failed to retrieve Firebase Instance Id");
                                        str5 = null;
                                    }
                                }
                            } catch (Exception unused2) {
                                this.a.d().y().a("Failed to obtain Firebase Analytics instance");
                                str5 = null;
                                p54 p54Var2 = this.a;
                                jA = p54Var2.F().e.a();
                                jMin = p54Var2.G;
                                if (jA != 0) {
                                    jMin = Math.min(jMin, jA);
                                }
                                i();
                                int i2 = this.l;
                                boolean zA = this.a.z().A();
                                b44 b44VarF = this.a.F();
                                b44VarF.h();
                                long j4 = jMin;
                                boolean z3 = b44VarF.o().getBoolean("deferred_analytics_collection", false);
                                i();
                                String str6 = this.n;
                                boolT = this.a.z().t("google_analytics_default_allow_ad_personalization_signals");
                                if (boolT == null) {
                                    boolValueOf = null;
                                } else {
                                    boolValueOf = Boolean.valueOf(!boolT.booleanValue());
                                }
                                long j5 = this.i;
                                List list = this.j;
                                String strI = this.a.F().q().i();
                                strQ = this.k;
                                if (strQ == null) {
                                    strQ = this.a.N().q();
                                    this.k = strQ;
                                }
                                String str7 = strQ;
                                cl4.b();
                                if (this.a.z().B(null, a24.p0)) {
                                    h();
                                    if (this.p != 0) {
                                        long jA2 = this.a.a().a() - this.p;
                                        if (this.o != null) {
                                            v();
                                        }
                                    }
                                    if (this.o == null) {
                                        v();
                                    }
                                    str2 = this.o;
                                } else {
                                    str2 = null;
                                }
                                at3 at3VarZ = this.a.z();
                                p54 p54Var3 = at3VarZ.a;
                                boolT2 = at3VarZ.t("google_analytics_sgtm_upload_enabled");
                                if (boolT2 == null) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = boolT2.booleanValue();
                                }
                                dk4.b();
                                if (this.a.z().B(null, a24.F0)) {
                                    sf4VarN = this.a.N();
                                    strS = s();
                                    if (sf4VarN.a.c().getPackageManager() != null) {
                                        try {
                                            i = 0;
                                            try {
                                                applicationInfoB = lr3.a(sf4VarN.a.c()).b(strS, 0);
                                                if (applicationInfoB != null) {
                                                    i = applicationInfoB.targetSdkVersion;
                                                }
                                            } catch (PackageManager.NameNotFoundException unused3) {
                                                sf4VarN.a.b();
                                                sf4VarN.a.d().u().b("PackageManager failed to find running app: app_id", strS);
                                            }
                                        } catch (PackageManager.NameNotFoundException unused4) {
                                            i = 0;
                                        }
                                        j3 = i;
                                    }
                                }
                                return new zzq(strS2, strT, str3, j, str4, 79000L, j2, str, zO, z, str5, 0L, j4, i2, zA, z3, str6, boolValueOf, j5, list, (String) null, strI, str7, str2, zBooleanValue, j3);
                            }
                        } catch (Exception unused5) {
                            z = z2;
                        }
                    }
                } catch (ClassNotFoundException unused6) {
                    z = z2;
                }
            }
            z = z2;
        } else {
            z = z2;
        }
        p54 p54Var4 = this.a;
        jA = p54Var4.F().e.a();
        jMin = p54Var4.G;
        if (jA != 0) {
            jMin = Math.min(jMin, jA);
        }
        i();
        int i3 = this.l;
        boolean zA2 = this.a.z().A();
        b44 b44VarF2 = this.a.F();
        b44VarF2.h();
        long j6 = jMin;
        boolean z4 = b44VarF2.o().getBoolean("deferred_analytics_collection", false);
        i();
        String str8 = this.n;
        boolT = this.a.z().t("google_analytics_default_allow_ad_personalization_signals");
        if (boolT == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(!boolT.booleanValue());
        }
        long j7 = this.i;
        List list2 = this.j;
        String strI2 = this.a.F().q().i();
        strQ = this.k;
        if (strQ == null) {
            strQ = this.a.N().q();
            this.k = strQ;
        }
        String str9 = strQ;
        cl4.b();
        if (this.a.z().B(null, a24.p0)) {
            h();
            if (this.p != 0) {
                long jA3 = this.a.a().a() - this.p;
                if (this.o != null && jA3 > 86400000 && this.q == null) {
                    v();
                }
            }
            if (this.o == null) {
                v();
            }
            str2 = this.o;
        } else {
            str2 = null;
        }
        at3 at3VarZ2 = this.a.z();
        p54 p54Var5 = at3VarZ2.a;
        boolT2 = at3VarZ2.t("google_analytics_sgtm_upload_enabled");
        if (boolT2 == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = boolT2.booleanValue();
        }
        dk4.b();
        if (this.a.z().B(null, a24.F0)) {
            sf4VarN = this.a.N();
            strS = s();
            if (sf4VarN.a.c().getPackageManager() != null) {
                i = 0;
                applicationInfoB = lr3.a(sf4VarN.a.c()).b(strS, 0);
                if (applicationInfoB != null) {
                    i = applicationInfoB.targetSdkVersion;
                }
                j3 = i;
            }
        }
        return new zzq(strS2, strT, str3, j, str4, 79000L, j2, str, zO, z, str5, 0L, j6, i3, zA2, z4, str8, boolValueOf, j7, list2, (String) null, strI2, str9, str2, zBooleanValue, j3);
    }

    public final String r() {
        i();
        return this.n;
    }

    public final String s() {
        i();
        c82.h(this.c);
        return this.c;
    }

    public final String t() {
        h();
        i();
        c82.h(this.m);
        return this.m;
    }

    public final List u() {
        return this.j;
    }

    public final void v() {
        String str;
        h();
        boolean zJ = this.a.F().q().j(zzha.ANALYTICS_STORAGE);
        p54 p54Var = this.a;
        if (zJ) {
            byte[] bArr = new byte[16];
            p54Var.N().u().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            p54Var.d().q().a("Analytics Storage consent is not granted");
            str = null;
        }
        this.a.d().q().a(String.format("Resetting session stitching token to %s", str == null ? "null" : "not null"));
        this.o = str;
        this.p = this.a.a().a();
    }

    public final boolean w(String str) {
        String str2 = this.q;
        boolean z = false;
        if (str2 != null && !str2.equals(str)) {
            z = true;
        }
        this.q = str;
        return z;
    }
}
