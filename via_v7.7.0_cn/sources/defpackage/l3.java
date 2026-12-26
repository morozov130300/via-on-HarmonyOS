package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class l3 implements k3 {
    public static volatile k3 c;
    public final v5 a;
    public final Map b;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements k3.a {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }
    }

    public l3(v5 v5Var) {
        c82.h(v5Var);
        this.a = v5Var;
        this.b = new ConcurrentHashMap();
    }

    public static k3 c(d31 d31Var, Context context, g73 g73Var) {
        c82.h(d31Var);
        c82.h(context);
        c82.h(g73Var);
        c82.h(context.getApplicationContext());
        if (c == null) {
            synchronized (l3.class) {
                try {
                    if (c == null) {
                        Bundle bundle = new Bundle(1);
                        if (d31Var.u()) {
                            g73Var.a(zb0.class, new Executor() { // from class: ur3
                                @Override // java.util.concurrent.Executor
                                public final void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new qw0() { // from class: su3
                                @Override // defpackage.qw0
                                public final void a(lw0 lw0Var) {
                                    l3.d(lw0Var);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", d31Var.t());
                        }
                        c = new l3(z14.q(context, null, null, null, bundle).n());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public static /* synthetic */ void d(lw0 lw0Var) {
        throw null;
    }

    @Override // defpackage.k3
    public k3.a a(String str, k3.b bVar) {
        Object i54Var;
        c82.h(bVar);
        if (!ex3.d(str) || e(str)) {
            return null;
        }
        v5 v5Var = this.a;
        if ("fiam".equals(str)) {
            i54Var = new m14(v5Var, bVar);
        } else {
            i54Var = "clx".equals(str) ? new i54(v5Var, bVar) : null;
        }
        if (i54Var == null) {
            return null;
        }
        this.b.put(str, i54Var);
        return new a(str);
    }

    @Override // defpackage.k3
    public void b(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (ex3.d(str) && ex3.b(str2, bundle) && ex3.a(str, str2, bundle)) {
            if ("clx".equals(str) && "_ae".equals(str2)) {
                bundle.putLong("_r", 1L);
            }
            this.a.a(str, str2, bundle);
        }
    }

    public final boolean e(String str) {
        return (str.isEmpty() || !this.b.containsKey(str) || this.b.get(str) == null) ? false : true;
    }
}
