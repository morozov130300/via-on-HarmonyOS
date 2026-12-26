package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class y14 {
    public static final Object h = new Object();
    public final String a;
    public final s14 b;
    public final Object c;
    public final Object d;
    public final Object e = new Object();
    public volatile Object f = null;
    public volatile Object g = null;

    public /* synthetic */ y14(String str, Object obj, Object obj2, s14 s14Var, w14 w14Var) {
        this.a = str;
        this.c = obj;
        this.d = obj2;
        this.b = s14Var;
    }

    public final Object a(Object obj) {
        synchronized (this.e) {
        }
        if (obj != null) {
            return obj;
        }
        if (u14.a == null) {
            return this.c;
        }
        synchronized (h) {
            try {
                if (is3.a()) {
                    return this.g == null ? this.c : this.g;
                }
                try {
                    for (y14 y14Var : a24.a) {
                        if (is3.a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objZza = null;
                        try {
                            s14 s14Var = y14Var.b;
                            if (s14Var != null) {
                                objZza = s14Var.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (h) {
                            y14Var.g = objZza;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                s14 s14Var2 = this.b;
                if (s14Var2 == null) {
                    return this.c;
                }
                try {
                    return s14Var2.zza();
                } catch (IllegalStateException unused3) {
                    return this.c;
                } catch (SecurityException unused4) {
                    return this.c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String b() {
        return this.a;
    }
}
