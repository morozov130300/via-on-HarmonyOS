package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class p3 {
    public final rh0 a;
    public volatile q3 b;
    public volatile yj c;
    public final List d;

    public p3(rh0 rh0Var, yj yjVar, q3 q3Var) {
        this.a = rh0Var;
        this.c = yjVar;
        this.d = new ArrayList();
        this.b = q3Var;
        f();
    }

    public static /* synthetic */ void a(p3 p3Var, q92 q92Var) {
        p3Var.getClass();
        np1.f().b("AnalyticsConnector now available.");
        k3 k3Var = (k3) q92Var.get();
        q80 q80Var = new q80(k3Var);
        e80 e80Var = new e80();
        if (g(k3Var, e80Var) == null) {
            np1.f().k("Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        np1.f().b("Registered Firebase Analytics listener.");
        wj wjVar = new wj();
        ge geVar = new ge(q80Var, 500, TimeUnit.MILLISECONDS);
        synchronized (p3Var) {
            try {
                Iterator it = p3Var.d.iterator();
                while (it.hasNext()) {
                    wjVar.a((xj) it.next());
                }
                e80Var.d(wjVar);
                e80Var.e(geVar);
                p3Var.c = wjVar;
                p3Var.b = geVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void c(p3 p3Var, xj xjVar) {
        synchronized (p3Var) {
            try {
                if (p3Var.c instanceof oj0) {
                    p3Var.d.add(xjVar);
                }
                p3Var.c.a(xjVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static k3.a g(k3 k3Var, e80 e80Var) {
        k3.a aVarA = k3Var.a("clx", e80Var);
        if (aVarA != null) {
            return aVarA;
        }
        np1.f().b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
        k3.a aVarA2 = k3Var.a("crash", e80Var);
        if (aVarA2 != null) {
            np1.f().k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
        }
        return aVarA2;
    }

    public q3 d() {
        return new q3() { // from class: n3
            @Override // defpackage.q3
            public final void a(String str, Bundle bundle) {
                this.a.b.a(str, bundle);
            }
        };
    }

    public yj e() {
        return new yj() { // from class: m3
            @Override // defpackage.yj
            public final void a(xj xjVar) {
                p3.c(this.a, xjVar);
            }
        };
    }

    public final void f() {
        this.a.a(new rh0.a() { // from class: o3
            @Override // rh0.a
            public final void a(q92 q92Var) {
                p3.a(this.a, q92Var);
            }
        });
    }

    public p3(rh0 rh0Var) {
        this(rh0Var, new oj0(), new rh3());
    }
}
