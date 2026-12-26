package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class xb0 {
    public final SharedPreferences a;
    public final d31 b;
    public final Object c;
    public yb3 d;
    public boolean e;
    public boolean f;
    public Boolean g;
    public final yb3 h;

    public xb0(d31 d31Var) {
        Object obj = new Object();
        this.c = obj;
        this.d = new yb3();
        this.e = false;
        this.f = false;
        this.h = new yb3();
        Context contextJ = d31Var.j();
        this.b = d31Var;
        this.a = CommonUtils.s(contextJ);
        Boolean boolB = b();
        this.g = boolB == null ? a(contextJ) : boolB;
        synchronized (obj) {
            try {
                if (d()) {
                    this.d.e(null);
                    this.e = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Boolean f(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e) {
            np1.f().e("Could not read data collection permission from manifest", e);
            return null;
        }
    }

    public final Boolean a(Context context) {
        Boolean boolF = f(context);
        if (boolF == null) {
            this.f = false;
            return null;
        }
        this.f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolF));
    }

    public final Boolean b() {
        if (!this.a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f = false;
        return Boolean.valueOf(this.a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    public void c(boolean z) {
        if (z) {
            this.h.e(null);
        } else {
            xu.a("An invalid data collection token was used.");
        }
    }

    public synchronized boolean d() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.g;
            zBooleanValue = bool != null ? bool.booleanValue() : this.b.t();
            e(zBooleanValue);
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    public final void e(boolean z) {
        String str;
        String str2 = z ? "ENABLED" : "DISABLED";
        if (this.g == null) {
            str = "global Firebase setting";
        } else {
            str = this.f ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        np1.f().b(String.format("Crashlytics automatic data collection %s by %s.", str2, str));
    }

    public xb3 g() {
        xb3 xb3VarA;
        synchronized (this.c) {
            xb3VarA = this.d.a();
        }
        return xb3VarA;
    }

    public xb3 h(Executor executor) {
        return ol3.j(executor, this.h.a(), g());
    }
}
