package defpackage;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class d31 {
    public static final Object k = new Object();
    public static final Map l = new w6();
    public final Context a;
    public final String b;
    public final q31 c;
    public final t10 d;
    public final tk1 g;
    public final q92 h;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean();
    public final List i = new CopyOnWriteArrayList();
    public final List j = new CopyOnWriteArrayList();

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface a {
        void a(boolean z);
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class b implements la.a {
        public static AtomicReference a = new AtomicReference();

        public static void c(Context context) {
            if (v62.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (a.get() == null) {
                    b bVar = new b();
                    if (v7.a(a, null, bVar)) {
                        la.c(application);
                        la.b().a(bVar);
                    }
                }
            }
        }

        @Override // la.a
        public void a(boolean z) {
            synchronized (d31.k) {
                try {
                    ArrayList arrayList = new ArrayList(d31.l.values());
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        d31 d31Var = (d31) obj;
                        if (d31Var.e.get()) {
                            d31Var.w(z);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class c extends BroadcastReceiver {
        public static AtomicReference b = new AtomicReference();
        public final Context a;

        public c(Context context) {
            this.a = context;
        }

        public static void b(Context context) {
            if (b.get() == null) {
                c cVar = new c(context);
                if (v7.a(b, null, cVar)) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (d31.k) {
                try {
                    Iterator it = d31.l.values().iterator();
                    while (it.hasNext()) {
                        ((d31) it.next()).p();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c();
        }
    }

    public d31(final Context context, String str, q31 q31Var) {
        this.a = (Context) c82.h(context);
        this.b = c82.d(str);
        this.c = (q31) c82.h(q31Var);
        r43 r43VarB = FirebaseInitProvider.b();
        s31.b("Firebase");
        s31.b("ComponentDiscovery");
        List listB = h10.c(context, ComponentDiscoveryService.class).b();
        s31.a();
        s31.b("Runtime");
        t10.b bVarF = t10.m(UiExecutor.INSTANCE).d(listB).c(new FirebaseCommonRegistrar()).c(new ExecutorsRegistrar()).b(u00.q(context, Context.class, new Class[0])).b(u00.q(this, d31.class, new Class[0])).b(u00.q(q31Var, q31.class, new Class[0])).f(new m10());
        if (xk3.a(context) && FirebaseInitProvider.c()) {
            bVarF.b(u00.q(r43VarB, r43.class, new Class[0]));
        }
        t10 t10VarE = bVarF.e();
        this.d = t10VarE;
        s31.a();
        this.g = new tk1(new q92() { // from class: b31
            @Override // defpackage.q92
            public final Object get() {
                return d31.b(this.a, context);
            }
        });
        this.h = t10VarE.c(of0.class);
        g(new a() { // from class: c31
            @Override // d31.a
            public final void a(boolean z) {
                d31.a(this.a, z);
            }
        });
        s31.a();
    }

    public static /* synthetic */ void a(d31 d31Var, boolean z) {
        if (z) {
            d31Var.getClass();
        } else {
            ((of0) d31Var.h.get()).g();
        }
    }

    public static /* synthetic */ yb0 b(d31 d31Var, Context context) {
        return new yb0(context, d31Var.o(), (ga2) d31Var.d.a(ga2.class));
    }

    public static List k(Context context) {
        ArrayList arrayList;
        synchronized (k) {
            arrayList = new ArrayList(l.values());
        }
        return arrayList;
    }

    public static d31 l() {
        d31 d31Var;
        synchronized (k) {
            try {
                d31Var = (d31) l.get("[DEFAULT]");
                if (d31Var == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + y82.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d31Var;
    }

    public static d31 q(Context context) {
        synchronized (k) {
            try {
                if (l.containsKey("[DEFAULT]")) {
                    return l();
                }
                q31 q31VarA = q31.a(context);
                if (q31VarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return r(context, q31VarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static d31 r(Context context, q31 q31Var) {
        return s(context, q31Var, "[DEFAULT]");
    }

    public static d31 s(Context context, q31 q31Var, String str) {
        d31 d31Var;
        b.c(context);
        String strV = v(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            Map map = l;
            c82.l(!map.containsKey(strV), "FirebaseApp name " + strV + " already exists!");
            c82.i(context, "Application context cannot be null.");
            d31Var = new d31(context, strV, q31Var);
            map.put(strV, d31Var);
        }
        d31Var.p();
        return d31Var;
    }

    public static String v(String str) {
        return str.trim();
    }

    public boolean equals(Object obj) {
        if (obj instanceof d31) {
            return this.b.equals(((d31) obj).m());
        }
        return false;
    }

    public void g(a aVar) {
        h();
        if (this.e.get() && la.b().d()) {
            aVar.a(true);
        }
        this.i.add(aVar);
    }

    public final void h() {
        c82.l(!this.f.get(), "FirebaseApp was deleted");
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public Object i(Class cls) {
        h();
        return this.d.a(cls);
    }

    public Context j() {
        h();
        return this.a;
    }

    public String m() {
        h();
        return this.b;
    }

    public q31 n() {
        h();
        return this.c;
    }

    public String o() {
        return ib.a(m().getBytes(Charset.defaultCharset())) + "+" + ib.a(n().c().getBytes(Charset.defaultCharset()));
    }

    public final void p() {
        if (!xk3.a(this.a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + m());
            c.b(this.a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + m());
        this.d.p(u());
        ((of0) this.h.get()).g();
    }

    public boolean t() {
        h();
        return ((yb0) this.g.get()).b();
    }

    public String toString() {
        return fw1.c(this).a("name", this.b).a("options", this.c).toString();
    }

    public boolean u() {
        return "[DEFAULT]".equals(m());
    }

    public final void w(boolean z) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(z);
        }
    }
}
