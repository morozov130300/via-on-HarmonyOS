package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class k80 {
    public final Context a;
    public final d31 b;
    public final xb0 c;
    public l80 f;
    public l80 g;
    public boolean h;
    public i80 i;
    public final if1 j;
    public final e11 k;
    public final yj l;
    public final q3 m;
    public final ExecutorService n;
    public final f80 o;
    public final m80 p;
    public final long e = System.currentTimeMillis();
    public final dz1 d = new dz1();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements Callable {
        public final /* synthetic */ zw2 c;

        public a(zw2 zw2Var) {
            this.c = zw2Var;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public xb3 call() {
            return k80.this.f(this.c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements Runnable {
        public final /* synthetic */ zw2 c;

        public b(zw2 zw2Var) {
            this.c = zw2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            k80.this.f(this.c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements Callable {
        public c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            try {
                boolean zD = k80.this.f.d();
                if (!zD) {
                    np1.f().k("Initialization marker file was not properly removed.");
                }
                return Boolean.valueOf(zD);
            } catch (Exception e) {
                np1.f().e("Problem encountered deleting Crashlytics initialization marker.", e);
                return Boolean.FALSE;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements Callable {
        public d() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            return Boolean.valueOf(k80.this.i.s());
        }
    }

    public k80(d31 d31Var, if1 if1Var, m80 m80Var, xb0 xb0Var, yj yjVar, q3 q3Var, e11 e11Var, ExecutorService executorService) {
        this.b = d31Var;
        this.c = xb0Var;
        this.a = d31Var.j();
        this.j = if1Var;
        this.p = m80Var;
        this.l = yjVar;
        this.m = q3Var;
        this.n = executorService;
        this.k = e11Var;
        this.o = new f80(executorService);
    }

    public static String i() {
        return "18.3.7";
    }

    public static boolean j(String str, boolean z) {
        if (!z) {
            np1.f().i("Configured not to require a build ID.");
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".     |  | ");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".   \\ |  | /");
        Log.e("FirebaseCrashlytics", ".    \\    /");
        Log.e("FirebaseCrashlytics", ".     \\  /");
        Log.e("FirebaseCrashlytics", ".      \\/");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".      /\\");
        Log.e("FirebaseCrashlytics", ".     /  \\");
        Log.e("FirebaseCrashlytics", ".    /    \\");
        Log.e("FirebaseCrashlytics", ".   / |  | \\");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".");
        return false;
    }

    public final void d() {
        try {
            this.h = Boolean.TRUE.equals((Boolean) ol3.f(this.o.g(new d())));
        } catch (Exception unused) {
            this.h = false;
        }
    }

    public boolean e() {
        return this.f.c();
    }

    public final xb3 f(zw2 zw2Var) {
        m();
        try {
            this.l.a(new xj() { // from class: j80
                @Override // defpackage.xj
                public final void a(String str) {
                    this.a.k(str);
                }
            });
            this.i.R();
            if (!zw2Var.b().b.a) {
                np1.f().b("Collection of crash reports disabled in Crashlytics settings.");
                return dc3.d(new RuntimeException("Collection of crash reports disabled in Crashlytics settings."));
            }
            if (!this.i.z(zw2Var)) {
                np1.f().k("Previous sessions could not be finalized.");
            }
            return this.i.T(zw2Var.a());
        } catch (Exception e) {
            np1.f().e("Crashlytics encountered a problem during asynchronous initialization.", e);
            return dc3.d(e);
        } finally {
            l();
        }
    }

    public xb3 g(zw2 zw2Var) {
        return ol3.h(this.n, new a(zw2Var));
    }

    public final void h(zw2 zw2Var) {
        Future<?> futureSubmit = this.n.submit(new b(zw2Var));
        np1.f().b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            np1.f().e("Crashlytics was interrupted during initialization.", e);
        } catch (ExecutionException e2) {
            np1.f().e("Crashlytics encountered a problem during initialization.", e2);
        } catch (TimeoutException e3) {
            np1.f().e("Crashlytics timed out during initialization.", e3);
        }
    }

    public void k(String str) {
        this.i.W(System.currentTimeMillis() - this.e, str);
    }

    public void l() {
        this.o.g(new c());
    }

    public void m() {
        this.o.b();
        this.f.a();
        np1.f().i("Initialization marker file was created.");
    }

    public boolean n(l5 l5Var, zw2 zw2Var) {
        if (!j(l5Var.b, CommonUtils.k(this.a, "com.crashlytics.RequireBuildId", true))) {
            xu.a("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
            return false;
        }
        String string = new uv(this.j).toString();
        try {
            this.g = new l80("crash_marker", this.k);
            this.f = new l80("initialization_marker", this.k);
            cl3 cl3Var = new cl3(string, this.k, this.o);
            gp1 gp1Var = new gp1(this.k);
            this.i = new i80(this.a, this.o, this.j, this.c, this.k, this.g, l5Var, cl3Var, gp1Var, gw2.g(this.a, this.j, this.k, l5Var, gp1Var, cl3Var, new at1(1024, new mg2(10)), zw2Var, this.d), this.p, this.m);
            boolean zE = e();
            d();
            this.i.x(string, Thread.getDefaultUncaughtExceptionHandler(), zw2Var);
            if (!zE || !CommonUtils.c(this.a)) {
                np1.f().b("Successfully configured exception handler.");
                return true;
            }
            np1.f().b("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            h(zw2Var);
            return false;
        } catch (Exception e) {
            np1.f().e("Crashlytics was not started due to an exception during initialization", e);
            this.i = null;
            return false;
        }
    }
}
