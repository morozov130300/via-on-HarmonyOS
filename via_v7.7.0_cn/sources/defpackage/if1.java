package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class if1 implements gh1 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = Pattern.quote("/");
    public final hh1 a;
    public final Context b;
    public final String c;
    public final o31 d;
    public final xb0 e;
    public String f;

    public if1(Context context, String str, o31 o31Var, xb0 xb0Var) {
        if (context == null) {
            py1.a("appContext must not be null");
            throw null;
        }
        if (str == null) {
            py1.a("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = o31Var;
        this.e = xb0Var;
        this.a = new hh1();
    }

    public static String c() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        return g.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    public static boolean k(String str) {
        return str != null && str.startsWith("SYN_");
    }

    @Override // defpackage.gh1
    public synchronized String a() {
        String strB;
        try {
            String str = this.f;
            if (str != null) {
                return str;
            }
            np1.f().i("Determining Crashlytics installation ID...");
            SharedPreferences sharedPreferencesS = CommonUtils.s(this.b);
            String string = sharedPreferencesS.getString("firebase.installation.id", null);
            np1.f().i("Cached Firebase Installation ID: " + string);
            if (this.e.d()) {
                String strD = d();
                np1.f().i("Fetched Firebase Installation ID: " + strD);
                if (strD == null) {
                    strD = string == null ? c() : string;
                }
                if (strD.equals(string)) {
                    strB = l(sharedPreferencesS);
                    this.f = strB;
                } else {
                    strB = b(strD, sharedPreferencesS);
                    this.f = strB;
                }
            } else if (k(string)) {
                strB = l(sharedPreferencesS);
                this.f = strB;
            } else {
                strB = b(c(), sharedPreferencesS);
                this.f = strB;
            }
            if (strB == null) {
                np1.f().k("Unable to determine Crashlytics Install Id, creating a new one.");
                this.f = b(c(), sharedPreferencesS);
            }
            np1.f().i("Crashlytics installation ID: " + this.f);
            return this.f;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized String b(String str, SharedPreferences sharedPreferences) {
        String strE;
        strE = e(UUID.randomUUID().toString());
        np1.f().i("Created new Crashlytics installation ID: " + strE + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strE).putString("firebase.installation.id", str).apply();
        return strE;
    }

    public final String d() {
        try {
            return (String) ol3.f(this.d.getId());
        } catch (Exception e) {
            np1.f().l("Failed to retrieve Firebase Installations ID.", e);
            return null;
        }
    }

    public String f() {
        return this.c;
    }

    public String g() {
        return this.a.a(this.b);
    }

    public String h() {
        return String.format(Locale.US, "%s/%s", m(Build.MANUFACTURER), m(Build.MODEL));
    }

    public String i() {
        return m(Build.VERSION.INCREMENTAL);
    }

    public String j() {
        return m(Build.VERSION.RELEASE);
    }

    public final String l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    public final String m(String str) {
        return str.replaceAll(h, "");
    }
}
