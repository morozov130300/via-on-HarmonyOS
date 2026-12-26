package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.startup.InitializationProvider;
import androidx.startup.StartupException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class u5 {
    public static volatile u5 d;
    public static final Object e = new Object();
    public final Context c;
    public final Set b = new HashSet();
    public final Map a = new HashMap();

    public u5(Context context) {
        this.c = context.getApplicationContext();
    }

    public static u5 d(Context context) {
        if (d == null) {
            synchronized (e) {
                try {
                    if (d == null) {
                        d = new u5(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public void a() {
        try {
            try {
                kf3.a("Startup");
                b(this.c.getPackageManager().getProviderInfo(new ComponentName(this.c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
                kf3.b();
            } catch (PackageManager.NameNotFoundException e2) {
                throw new StartupException(e2);
            }
        } catch (Throwable th) {
            kf3.b();
            throw th;
        }
    }

    public void b(Bundle bundle) {
        String string = this.c.getString(ec2.a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (pg1.class.isAssignableFrom(cls)) {
                            this.b.add(cls);
                        }
                    }
                }
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    c((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e2) {
                throw new StartupException(e2);
            }
        }
    }

    public final Object c(Class cls, Set set) {
        Object objA;
        if (kf3.d()) {
            try {
                kf3.a(cls.getSimpleName());
            } catch (Throwable th) {
                kf3.b();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.a.containsKey(cls)) {
            objA = this.a.get(cls);
        } else {
            set.add(cls);
            try {
                pg1 pg1Var = (pg1) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listB = pg1Var.b();
                if (!listB.isEmpty()) {
                    for (Class cls2 : listB) {
                        if (!this.a.containsKey(cls2)) {
                            c(cls2, set);
                        }
                    }
                }
                objA = pg1Var.a(this.c);
                set.remove(cls);
                this.a.put(cls, objA);
            } catch (Throwable th2) {
                throw new StartupException(th2);
            }
        }
        kf3.b();
        return objA;
    }
}
