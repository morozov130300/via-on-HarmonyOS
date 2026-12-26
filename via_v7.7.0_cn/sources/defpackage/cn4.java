package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class cn4 {
    public static final cn4 e = new cn4(true, 3, 1, null, null);
    public final boolean a;
    public final String b;
    public final Throwable c;
    public final int d;

    public cn4(boolean z, int i, int i2, String str, Throwable th) {
        this.a = z;
        this.d = i;
        this.b = str;
        this.c = th;
    }

    public static cn4 b() {
        return e;
    }

    public static cn4 c(String str) {
        return new cn4(false, 1, 5, str, null);
    }

    public static cn4 d(String str, Throwable th) {
        return new cn4(false, 1, 5, str, th);
    }

    public static cn4 f(int i) {
        return new cn4(true, i, 1, null, null);
    }

    public static cn4 g(int i, int i2, String str, Throwable th) {
        return new cn4(false, i, i2, str, th);
    }

    public String a() {
        return this.b;
    }

    public final void e() {
        if (this.a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.c != null) {
            Log.d("GoogleCertificatesRslt", a(), this.c);
        } else {
            Log.d("GoogleCertificatesRslt", a());
        }
    }
}
