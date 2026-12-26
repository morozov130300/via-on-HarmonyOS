package defpackage;

import android.app.Activity;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class l7 {
    public static /* synthetic */ void a(Runnable runnable) {
        try {
            runnable.run();
        } catch (Exception e) {
            he3.j(e);
        }
    }

    public static void b(final Runnable runnable) {
        if (runnable == null) {
            return;
        }
        tk2.c().d(new Runnable() { // from class: k7
            @Override // java.lang.Runnable
            public final void run() {
                l7.a(runnable);
            }
        });
    }

    public static void c(Activity activity, Runnable runnable) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        activity.runOnUiThread(runnable);
    }

    public static void d(Fragment fragment, Runnable runnable) {
        if (fragment == null || !fragment.d1() || fragment.e1()) {
            return;
        }
        fragment.f0().runOnUiThread(runnable);
    }
}
