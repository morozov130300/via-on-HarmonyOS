package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ji3 {
    public final Context a;
    public final z9 b;
    public final ax0 c;
    public final kr3 d;
    public final Executor e;
    public final x73 f;
    public final uy g;
    public final uy h;
    public final ey i;

    public ji3(Context context, z9 z9Var, ax0 ax0Var, kr3 kr3Var, Executor executor, x73 x73Var, uy uyVar, uy uyVar2, ey eyVar) {
        this.a = context;
        this.b = z9Var;
        this.c = ax0Var;
        this.d = kr3Var;
        this.e = executor;
        this.f = x73Var;
        this.g = uyVar;
        this.h = uyVar2;
        this.i = eyVar;
    }

    public static /* synthetic */ Object b(ji3 ji3Var, Iterable iterable, kg3 kg3Var, long j) {
        ji3Var.c.X(iterable);
        ji3Var.c.W(kg3Var, ji3Var.g.a() + j);
        return null;
    }

    public static /* synthetic */ Object c(ji3 ji3Var) {
        ji3Var.i.a();
        return null;
    }

    public static /* synthetic */ Object e(ji3 ji3Var, Iterable iterable) {
        ji3Var.c.z(iterable);
        return null;
    }

    public static /* synthetic */ Object f(ji3 ji3Var, kg3 kg3Var, int i) {
        ji3Var.d.a(kg3Var, i + 1);
        return null;
    }

    public static /* synthetic */ Object g(ji3 ji3Var, kg3 kg3Var, long j) {
        ji3Var.c.W(kg3Var, ji3Var.g.a() + j);
        return null;
    }

    public static /* synthetic */ Object h(ji3 ji3Var, Map map) {
        ji3Var.getClass();
        for (Map.Entry entry : map.entrySet()) {
            ji3Var.i.d(((Integer) entry.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final ji3 ji3Var, final kg3 kg3Var, final int i, Runnable runnable) {
        ji3Var.getClass();
        try {
            x73 x73Var = ji3Var.f;
            final ax0 ax0Var = ji3Var.c;
            Objects.requireNonNull(ax0Var);
            x73Var.e(new x73.a() { // from class: ai3
                @Override // x73.a
                public final Object a() {
                    return Integer.valueOf(ax0Var.y());
                }
            });
            if (ji3Var.k()) {
                ji3Var.l(kg3Var, i);
            } else {
                ji3Var.f.e(new x73.a() { // from class: bi3
                    @Override // x73.a
                    public final Object a() {
                        return ji3.f(this.a, kg3Var, i);
                    }
                });
            }
        } catch (SynchronizationException unused) {
            ji3Var.d.a(kg3Var, i + 1);
        } finally {
            runnable.run();
        }
    }

    public rw0 j(jg3 jg3Var) {
        x73 x73Var = this.f;
        final ey eyVar = this.i;
        Objects.requireNonNull(eyVar);
        return jg3Var.b(rw0.a().i(this.g.a()).k(this.h.a()).j("GDT_CLIENT_METRICS").h(new vv0(zv0.b("proto"), ((fy) x73Var.e(new x73.a() { // from class: zh3
            @Override // x73.a
            public final Object a() {
                return eyVar.b();
            }
        })).f())).d());
    }

    public boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public BackendResponse l(final kg3 kg3Var, int i) {
        BackendResponse backendResponseA;
        jg3 jg3VarA = this.b.a(kg3Var.b());
        BackendResponse backendResponseE = BackendResponse.e(0L);
        final long j = 0;
        while (true) {
            boolean zBooleanValue = ((Boolean) this.f.e(new x73.a() { // from class: ci3
                @Override // x73.a
                public final Object a() {
                    return Boolean.valueOf(this.a.c.S(kg3Var));
                }
            })).booleanValue();
            x73 x73Var = this.f;
            if (!zBooleanValue) {
                final kg3 kg3Var2 = kg3Var;
                x73Var.e(new x73.a() { // from class: ii3
                    @Override // x73.a
                    public final Object a() {
                        return ji3.g(this.a, kg3Var2, j);
                    }
                });
                return backendResponseE;
            }
            final Iterable iterable = (Iterable) x73Var.e(new x73.a() { // from class: di3
                @Override // x73.a
                public final Object a() {
                    return this.a.c.A(kg3Var);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return backendResponseE;
            }
            if (jg3VarA == null) {
                op1.b("Uploader", "Unknown backend for %s, deleting event batch for it...", kg3Var);
                backendResponseA = BackendResponse.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((r52) it.next()).b());
                }
                if (kg3Var.e()) {
                    arrayList.add(j(jg3VarA));
                }
                backendResponseA = jg3VarA.a(aa.a().b(arrayList).c(kg3Var.c()).a());
            }
            backendResponseE = backendResponseA;
            BackendResponse.Status statusC = backendResponseE.c();
            BackendResponse.Status status = BackendResponse.Status.TRANSIENT_ERROR;
            x73 x73Var2 = this.f;
            if (statusC == status) {
                final kg3 kg3Var3 = kg3Var;
                x73Var2.e(new x73.a() { // from class: ei3
                    @Override // x73.a
                    public final Object a() {
                        return ji3.b(this.a, iterable, kg3Var3, j);
                    }
                });
                this.d.b(kg3Var3, i + 1, true);
                return backendResponseE;
            }
            kg3 kg3Var4 = kg3Var;
            x73Var2.e(new x73.a() { // from class: fi3
                @Override // x73.a
                public final Object a() {
                    return ji3.e(this.a, iterable);
                }
            });
            if (backendResponseE.c() == BackendResponse.Status.OK) {
                long jMax = Math.max(j, backendResponseE.b());
                if (kg3Var4.e()) {
                    this.f.e(new x73.a() { // from class: gi3
                        @Override // x73.a
                        public final Object a() {
                            return ji3.c(this.a);
                        }
                    });
                }
                j = jMax;
            } else if (backendResponseE.c() == BackendResponse.Status.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strJ = ((r52) it2.next()).b().j();
                    if (map.containsKey(strJ)) {
                        map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                    } else {
                        map.put(strJ, 1);
                    }
                }
                this.f.e(new x73.a() { // from class: hi3
                    @Override // x73.a
                    public final Object a() {
                        return ji3.h(this.a, map);
                    }
                });
            }
            kg3Var = kg3Var4;
        }
    }

    public void m(final kg3 kg3Var, final int i, final Runnable runnable) {
        this.e.execute(new Runnable() { // from class: yh3
            @Override // java.lang.Runnable
            public final void run() {
                ji3.i(this.c, kg3Var, i, runnable);
            }
        });
    }
}
