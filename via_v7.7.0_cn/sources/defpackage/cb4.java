package defpackage;

import android.app.Activity;
import android.os.Bundle;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class cb4 extends l34 {
    public volatile oa4 c;
    public volatile oa4 d;
    public oa4 e;
    public final Map f;
    public Activity g;
    public volatile boolean h;
    public volatile oa4 i;
    public oa4 j;
    public boolean k;
    public final Object l;

    public cb4(p54 p54Var) {
        super(p54Var);
        this.l = new Object();
        this.f = new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ void w(cb4 cb4Var, Bundle bundle, oa4 oa4Var, oa4 oa4Var2, long j) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        cb4Var.o(oa4Var, oa4Var2, j, true, cb4Var.a.N().x0(null, "screen_view", bundle, null, false));
    }

    public final void A(Activity activity) {
        synchronized (this.l) {
            this.k = false;
            this.h = true;
        }
        long jB = this.a.a().b();
        if (!this.a.z().D()) {
            this.c = null;
            this.a.f().z(new xa4(this, jB));
        } else {
            oa4 oa4VarF = F(activity);
            this.d = this.c;
            this.c = null;
            this.a.f().z(new ya4(this, oa4VarF, jB));
        }
    }

    public final void B(Activity activity) {
        synchronized (this.l) {
            this.k = true;
            if (activity != this.g) {
                synchronized (this.l) {
                    this.g = activity;
                    this.h = false;
                }
                if (this.a.z().D()) {
                    this.i = null;
                    this.a.f().z(new ab4(this));
                }
            }
        }
        if (!this.a.z().D()) {
            this.c = this.i;
            this.a.f().z(new va4(this));
        } else {
            G(activity, F(activity), false);
            mz3 mz3VarY = this.a.y();
            mz3VarY.a.f().z(new mx3(mz3VarY, mz3VarY.a.a().b()));
        }
    }

    public final void C(Activity activity, Bundle bundle) {
        oa4 oa4Var;
        if (!this.a.z().D() || bundle == null || (oa4Var = (oa4) this.f.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", oa4Var.c);
        bundle2.putString("name", oa4Var.a);
        bundle2.putString("referrer_name", oa4Var.b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (r1 <= 100) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b4, code lost:
    
        if (r1 <= 100) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D(android.app.Activity r4, java.lang.String r5, java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb4.D(android.app.Activity, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        if (r2 > 100) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        if (r4 > 100) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E(android.os.Bundle r13, long r14) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb4.E(android.os.Bundle, long):void");
    }

    public final oa4 F(Activity activity) {
        c82.h(activity);
        oa4 oa4Var = (oa4) this.f.get(activity);
        if (oa4Var == null) {
            oa4 oa4Var2 = new oa4(null, t(activity.getClass(), "Activity"), this.a.N().t0());
            this.f.put(activity, oa4Var2);
            oa4Var = oa4Var2;
        }
        return this.i != null ? this.i : oa4Var;
    }

    public final void G(Activity activity, oa4 oa4Var, boolean z) {
        oa4 oa4Var2;
        oa4 oa4Var3 = this.c == null ? this.d : this.c;
        if (oa4Var.b == null) {
            oa4Var2 = new oa4(oa4Var.a, activity != null ? t(activity.getClass(), "Activity") : null, oa4Var.c, oa4Var.e, oa4Var.f);
        } else {
            oa4Var2 = oa4Var;
        }
        this.d = this.c;
        this.c = oa4Var2;
        this.a.f().z(new ta4(this, oa4Var2, oa4Var3, this.a.a().b(), z));
    }

    @Override // defpackage.l34
    public final boolean n() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00b9  */
    public final void o(oa4 oa4Var, oa4 oa4Var2, long j, boolean z, Bundle bundle) {
        long j2;
        h();
        boolean z2 = false;
        boolean z3 = (oa4Var2 != null && oa4Var2.c == oa4Var.c && pa4.a(oa4Var2.b, oa4Var.b) && pa4.a(oa4Var2.a, oa4Var.a)) ? false : true;
        if (z && this.e != null) {
            z2 = true;
        }
        if (z3) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            sf4.y(oa4Var, bundle2, true);
            if (oa4Var2 != null) {
                String str = oa4Var2.a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = oa4Var2.b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", oa4Var2.c);
            }
            if (z2) {
                vd4 vd4Var = this.a.M().f;
                long j3 = j - vd4Var.b;
                vd4Var.b = j;
                if (j3 > 0) {
                    this.a.N().w(bundle2, j3);
                }
            }
            if (!this.a.z().D()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = true != oa4Var.e ? "auto" : "app";
            long jA = this.a.a().a();
            if (oa4Var.e) {
                long j4 = oa4Var.f;
                if (j4 == 0) {
                    j2 = jA;
                } else {
                    j2 = j4;
                }
            } else {
                j2 = jA;
            }
            this.a.I().v(str3, "_vs", j2, bundle2);
        }
        if (z2) {
            p(this.e, true, j);
        }
        this.e = oa4Var;
        if (oa4Var.e) {
            this.j = oa4Var;
        }
        this.a.L().u(oa4Var);
    }

    public final void p(oa4 oa4Var, boolean z, long j) {
        this.a.y().n(this.a.a().b());
        if (!this.a.M().f.d(oa4Var != null && oa4Var.d, z, j) || oa4Var == null) {
            return;
        }
        oa4Var.d = false;
    }

    public final oa4 r() {
        return this.c;
    }

    public final oa4 s(boolean z) {
        i();
        h();
        oa4 oa4Var = this.e;
        return (z && oa4Var == null) ? this.j : oa4Var;
    }

    public final String t(Class cls, String str) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] strArrSplit = canonicalName.split("\\.");
        int length = strArrSplit.length;
        String str2 = length > 0 ? strArrSplit[length - 1] : "";
        int length2 = str2.length();
        this.a.z();
        if (length2 <= 100) {
            return str2;
        }
        this.a.z();
        return str2.substring(0, 100);
    }

    public final void y(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!this.a.z().D() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f.put(activity, new oa4(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void z(Activity activity) {
        synchronized (this.l) {
            try {
                if (activity == this.g) {
                    this.g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.a.z().D()) {
            this.f.remove(activity);
        }
    }
}
