package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class z14 {
    public static volatile z14 j;
    public final String a;
    public final sy b;
    public final ExecutorService c;
    public final v5 d;
    public final List e;
    public int f;
    public boolean g;
    public final String h;
    public volatile ux3 i;

    public z14(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !k(str2, str3)) {
            str = "FA";
            this.a = "FA";
        } else {
            this.a = str;
        }
        this.b = ve0.d();
        zw3.a();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new h04(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.d = new v5(this);
        this.e = new ArrayList();
        try {
            if (na4.b(context, "google_app_id", x44.a(context)) != null && !g()) {
                this.h = null;
                this.g = true;
                Log.w(str, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
                return;
            }
        } catch (IllegalStateException unused) {
        }
        if (k(str2, str3)) {
            this.h = str2;
        } else {
            this.h = "fa";
            if (str2 == null || str3 == null) {
                if ((str2 == null) ^ (str3 == null)) {
                    Log.w(this.a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.a, "Deferring to Google Analytics for Firebase for event data collection. https://firebase.google.com/docs/analytics");
            }
        }
        j(new dz3(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new x14(this));
        }
    }

    public static z14 q(Context context, String str, String str2, String str3, Bundle bundle) {
        c82.h(context);
        if (j == null) {
            synchronized (z14.class) {
                try {
                    if (j == null) {
                        j = new z14(context, str, str2, str3, bundle);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return j;
    }

    public final void B(String str) {
        j(new fz3(this, str));
    }

    public final void C(String str, String str2, Bundle bundle) {
        j(new ry3(this, str, str2, bundle));
    }

    public final void D(String str) {
        j(new hz3(this, str));
    }

    public final void E(String str, Bundle bundle) {
        i(null, str, bundle, false, true, null);
    }

    public final void F(String str, String str2, Bundle bundle) {
        i(str, str2, bundle, true, true, null);
    }

    public final void a(int i, String str, Object obj, Object obj2, Object obj3) {
        j(new e04(this, false, 5, str, obj, null, null));
    }

    public final void b(s74 s74Var) {
        c82.h(s74Var);
        synchronized (this.e) {
            for (int i = 0; i < this.e.size(); i++) {
                try {
                    if (s74Var.equals(((Pair) this.e.get(i)).first)) {
                        Log.w(this.a, "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            a14 a14Var = new a14(s74Var);
            this.e.add(new Pair(s74Var, a14Var));
            if (this.i != null) {
                try {
                    this.i.registerOnMeasurementEventListener(a14Var);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w(this.a, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            j(new r04(this, a14Var));
        }
    }

    public final void c(Bundle bundle) {
        j(new py3(this, bundle));
    }

    public final void d(Activity activity, String str, String str2) {
        j(new wy3(this, activity, str, str2));
    }

    public final boolean g() {
        try {
            Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, z14.class.getClassLoader());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final void h(Exception exc, boolean z, boolean z2) {
        Exception exc2;
        this.g |= z;
        if (z) {
            Log.w(this.a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            exc2 = exc;
            a(5, "Error with data collection. Data lost.", exc2, null, null);
        } else {
            exc2 = exc;
        }
        Log.w(this.a, "Error with data collection. Data lost.", exc2);
    }

    public final void i(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l) {
        j(new u04(this, l, str, str2, bundle, z, z2));
    }

    public final void j(x04 x04Var) {
        this.c.execute(x04Var);
    }

    public final boolean k(String str, String str2) {
        return (str2 == null || str == null || g()) ? false : true;
    }

    public final int l(String str) {
        dx3 dx3Var = new dx3();
        j(new j04(this, str, dx3Var));
        Integer num = (Integer) dx3.a0(dx3Var.X(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final long m() {
        dx3 dx3Var = new dx3();
        j(new wz3(this, dx3Var));
        Long lY = dx3Var.Y(500L);
        if (lY != null) {
            return lY.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.b.a()).nextLong();
        int i = this.f + 1;
        this.f = i;
        return jNextLong + ((long) i);
    }

    public final v5 n() {
        return this.d;
    }

    public final ux3 p(Context context, boolean z) {
        try {
            return sx3.asInterface(DynamiteModule.d(context, DynamiteModule.e, ModuleDescriptor.MODULE_ID).c("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.LoadingException e) {
            h(e, true, false);
            return null;
        }
    }

    public final String s() {
        dx3 dx3Var = new dx3();
        j(new uz3(this, dx3Var));
        return dx3Var.Z(50L);
    }

    public final String t() {
        dx3 dx3Var = new dx3();
        j(new a04(this, dx3Var));
        return dx3Var.Z(500L);
    }

    public final String u() {
        dx3 dx3Var = new dx3();
        j(new yz3(this, dx3Var));
        return dx3Var.Z(500L);
    }

    public final String v() {
        dx3 dx3Var = new dx3();
        j(new sz3(this, dx3Var));
        return dx3Var.Z(500L);
    }

    public final List w(String str, String str2) {
        dx3 dx3Var = new dx3();
        j(new ty3(this, str, str2, dx3Var));
        List list = (List) dx3.a0(dx3Var.X(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final Map x(String str, String str2, boolean z) {
        dx3 dx3Var = new dx3();
        j(new c04(this, str, str2, z, dx3Var));
        Bundle bundleX = dx3Var.X(5000L);
        if (bundleX == null || bundleX.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleX.size());
        for (String str3 : bundleX.keySet()) {
            Object obj = bundleX.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }
}
