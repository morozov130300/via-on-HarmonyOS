package mark.via;

import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebView;
import android.widget.Toast;
import com.tuyafeng.support.crash.a;
import defpackage.gx;
import defpackage.he3;
import defpackage.ii2;
import defpackage.k5;
import defpackage.l20;
import defpackage.l7;
import defpackage.ob0;
import defpackage.t11;
import defpackage.w01;
import defpackage.wg2;
import defpackage.yc0;
import java.io.File;
import mark.via.BrowserApp;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class BrowserApp extends Application {
    public static k5 c;
    public static String e;

    public static /* synthetic */ void a(Throwable th) {
        he3.e(th);
        wg2.a().c("UncaughtException", th.getMessage(), th);
    }

    public static /* synthetic */ void b(BrowserApp browserApp, Thread thread, Throwable th) {
        browserApp.getClass();
        try {
            String str = "Exception Happend\n" + thread + "\n" + th.toString();
            he3.e(th);
            Toast.makeText(browserApp, str, 0).show();
            wg2.a().c("UncaughtException", th.getMessage(), th);
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void c(final BrowserApp browserApp, final Thread thread, final Throwable th) {
        browserApp.getClass();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: jk
            @Override // java.lang.Runnable
            public final void run() {
                BrowserApp.b(this.c, thread, th);
            }
        });
    }

    public static /* synthetic */ void d(String str) {
        File parentFile = new File(str).getParentFile();
        if (parentFile == null) {
            return;
        }
        t11.f(parentFile);
        t11.L(parentFile);
    }

    public static k5 e() {
        return c;
    }

    public static String f() {
        return e;
    }

    public final void g() {
        a.b(new a.c() { // from class: gk
            @Override // com.tuyafeng.support.crash.a.c
            public final void a(Thread thread, Throwable th) {
                BrowserApp.c(this.a, thread, th);
            }
        });
        ii2.w(new l20() { // from class: hk
            @Override // defpackage.l20
            public final void accept(Object obj) {
                BrowserApp.a((Throwable) obj);
            }
        });
    }

    public final void h() {
        c = ob0.I().a(this);
    }

    public final void j() {
        final String strX = t11.x(this, "logs", "log.txt");
        if (strX == null) {
            return;
        }
        he3.h(new w01(strX, 5));
        if (c.k().C() < 20261222) {
            l7.b(new Runnable() { // from class: ik
                @Override // java.lang.Runnable
                public final void run() {
                    BrowserApp.d(strX);
                }
            });
        }
    }

    public final void k() {
        if (Build.VERSION.SDK_INT < 28) {
            return;
        }
        String processName = Application.getProcessName();
        String packageName = getPackageName();
        if (TextUtils.isEmpty(processName) || processName.equals(packageName)) {
            return;
        }
        WebView.setDataDirectorySuffix(processName);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        he3.a("BrowserApp::onCreate", new Object[0]);
        yc0.b(this);
        e = gx.b(this);
        i();
        h();
        j();
        g();
        k();
        he3.a("BrowserApp::onCreate, cost time: %d", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    public final void i() {
    }
}
