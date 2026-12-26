package com.google.android.gms.internal.measurement;

import defpackage.af4;
import defpackage.bg4;
import defpackage.hf4;
import defpackage.jf4;
import defpackage.jh4;
import defpackage.lf4;
import defpackage.ne4;
import defpackage.pd4;
import defpackage.pg4;
import defpackage.qg4;
import defpackage.rh4;
import defpackage.vg4;
import defpackage.wg4;
import defpackage.xe4;
import defpackage.xg4;
import defpackage.yg4;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class g0 extends d0 {
    private static final Map zza = new ConcurrentHashMap();
    private int zzd = -1;
    protected jh4 zzc = jh4.c();

    public static g0 n(Class cls) {
        Map map = zza;
        g0 g0Var = (g0) map.get(cls);
        if (g0Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                g0Var = (g0) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (g0Var != null) {
            return g0Var;
        }
        g0 g0Var2 = (g0) ((g0) rh4.j(cls)).C(6, null, null);
        if (g0Var2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, g0Var2);
        return g0Var2;
    }

    public static hf4 p() {
        return af4.g();
    }

    public static jf4 q() {
        return bg4.f();
    }

    public static jf4 r(jf4 jf4Var) {
        int size = jf4Var.size();
        return jf4Var.j(size == 0 ? 10 : size + size);
    }

    public static lf4 s() {
        return wg4.f();
    }

    public static lf4 t(lf4 lf4Var) {
        int size = lf4Var.size();
        return lf4Var.j(size == 0 ? 10 : size + size);
    }

    public static Object u(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static Object v(qg4 qg4Var, String str, Object[] objArr) {
        return new xg4(qg4Var, str, objArr);
    }

    public static void y(Class cls, g0 g0Var) {
        g0Var.x();
        zza.put(cls, g0Var);
    }

    public final boolean A() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final int B() {
        return vg4.a().b(getClass()).c(this);
    }

    public abstract Object C(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.measurement.d0
    public final int a(yg4 yg4Var) {
        if (A()) {
            int iK = k(yg4Var);
            if (iK >= 0) {
                return iK;
            }
            xe4.a("serialized size must be non-negative, was ", iK);
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iK2 = k(yg4Var);
        if (iK2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iK2;
            return iK2;
        }
        xe4.a("serialized size must be non-negative, was ", iK2);
        return 0;
    }

    @Override // defpackage.qg4
    public final int c() {
        if (A()) {
            int iK = k(null);
            if (iK >= 0) {
                return iK;
            }
            xe4.a("serialized size must be non-negative, was ", iK);
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iK2 = k(null);
        if (iK2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iK2;
            return iK2;
        }
        xe4.a("serialized size must be non-negative, was ", iK2);
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return vg4.a().b(getClass()).g(this, (g0) obj);
    }

    @Override // defpackage.rg4
    public final /* synthetic */ qg4 f() {
        return (g0) C(6, null, null);
    }

    @Override // defpackage.qg4
    public final /* synthetic */ pg4 g() {
        return (ne4) C(5, null, null);
    }

    @Override // defpackage.qg4
    public final void h(f0 f0Var) {
        vg4.a().b(getClass()).i(this, pd4.K(f0Var));
    }

    public final int hashCode() {
        if (A()) {
            return B();
        }
        int i = this.zzb;
        if (i != 0) {
            return i;
        }
        int iB = B();
        this.zzb = iB;
        return iB;
    }

    public final int k(yg4 yg4Var) {
        if (yg4Var != null) {
            return yg4Var.e(this);
        }
        return vg4.a().b(getClass()).e(this);
    }

    public final ne4 l() {
        return (ne4) C(5, null, null);
    }

    public final ne4 m() {
        ne4 ne4Var = (ne4) C(5, null, null);
        ne4Var.m(this);
        return ne4Var;
    }

    public final g0 o() {
        return (g0) C(4, null, null);
    }

    public final String toString() {
        return h0.a(this, super.toString());
    }

    public final void w() {
        vg4.a().b(getClass()).a(this);
        x();
    }

    public final void x() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void z(int i) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }
}
