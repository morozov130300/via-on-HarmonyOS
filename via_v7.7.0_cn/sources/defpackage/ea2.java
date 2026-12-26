package defpackage;

import android.os.Build;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ea2 {
    public final fa2 a;
    public boolean b;
    public Executor c;
    public Runnable d;

    public ea2(fa2 fa2Var) {
        this.a = fa2Var;
    }

    public static boolean c() {
        return Build.VERSION.SDK_INT >= 24 && np3.a("PROXY_OVERRIDE");
    }

    public static boolean d() {
        return Build.VERSION.SDK_INT >= 24 && np3.a("PROXY_OVERRIDE_REVERSE_BYPASS");
    }

    public fa2 b() {
        return this.a;
    }

    public boolean e() {
        if (this.b || !c() || !this.a.e()) {
            return false;
        }
        he3.a("start proxy", new Object[0]);
        r92.a aVarB = new r92.a().d(this.a.d()).g().b();
        if (d() && this.a.h()) {
            aVarB.j(true);
        }
        Set setC = this.a.c();
        if (setC != null) {
            Iterator it = setC.iterator();
            while (it.hasNext()) {
                aVarB.a((String) it.next());
            }
        }
        this.c = Executors.newCachedThreadPool();
        this.d = new Runnable() { // from class: da2
            @Override // java.lang.Runnable
            public final void run() {
                he3.a("webview proxy changed!", new Object[0]);
            }
        };
        s92.b().c(aVarB.e(), this.c, this.d);
        this.b = true;
        return true;
    }

    public boolean f() {
        if (!this.b || !c()) {
            return false;
        }
        he3.a("stop proxy", new Object[0]);
        s92.b().a(this.c, this.d);
        this.c = null;
        this.d = null;
        this.b = false;
        return true;
    }
}
