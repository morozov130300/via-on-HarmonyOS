package defpackage;

import android.os.Build;
import android.util.Log;
import android.webkit.WebSettings;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class hp3 {
    public static gp3 a(WebSettings webSettings) {
        try {
            return pp3.c().b(webSettings);
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e;
            }
            Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e);
            return new ip3();
        }
    }

    public static uj3 b(WebSettings webSettings) {
        if (op3.c0.d()) {
            return a(webSettings).a();
        }
        throw op3.a();
    }

    public static void c(WebSettings webSettings, boolean z) {
        if (!op3.Q.d()) {
            throw op3.a();
        }
        a(webSettings).b(z);
    }

    public static void d(WebSettings webSettings, int i) {
        v4.i iVar = op3.T;
        if (iVar.c()) {
            b5.a(webSettings, i);
        } else {
            if (!iVar.d()) {
                throw op3.a();
            }
            a(webSettings).c(i);
        }
    }

    public static void e(WebSettings webSettings, uj3 uj3Var) {
        if (!op3.c0.d()) {
            throw op3.a();
        }
        a(webSettings).d(uj3Var);
    }

    public static void f(WebSettings webSettings, int i) {
        if (!op3.i0.d()) {
            throw op3.a();
        }
        a(webSettings).e(i);
    }
}
