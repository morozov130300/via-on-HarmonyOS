package com.google.android.gms.internal.measurement;

import defpackage.f44;
import defpackage.jf4;
import defpackage.lf4;
import defpackage.rg4;
import defpackage.w54;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class v extends g0 implements rg4 {
    private static final v zza;
    private jf4 zzd = g0.q();
    private jf4 zze = g0.q();
    private lf4 zzf = g0.s();
    private lf4 zzg = g0.s();

    static {
        v vVar = new v();
        zza = vVar;
        g0.y(v.class, vVar);
    }

    public static w54 H() {
        return (w54) zza.l();
    }

    public static v J() {
        return zza;
    }

    public static /* synthetic */ void O(v vVar, Iterable iterable) {
        jf4 jf4Var = vVar.zzd;
        if (!jf4Var.b()) {
            vVar.zzd = g0.r(jf4Var);
        }
        d0.i(iterable, vVar.zzd);
    }

    public static /* synthetic */ void Q(v vVar, Iterable iterable) {
        jf4 jf4Var = vVar.zze;
        if (!jf4Var.b()) {
            vVar.zze = g0.r(jf4Var);
        }
        d0.i(iterable, vVar.zze);
    }

    public static /* synthetic */ void S(v vVar, Iterable iterable) {
        lf4 lf4Var = vVar.zzf;
        if (!lf4Var.b()) {
            vVar.zzf = g0.t(lf4Var);
        }
        d0.i(iterable, vVar.zzf);
    }

    public static /* synthetic */ void U(v vVar, Iterable iterable) {
        lf4 lf4Var = vVar.zzg;
        if (!lf4Var.b()) {
            vVar.zzg = g0.t(lf4Var);
        }
        d0.i(iterable, vVar.zzg);
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzd", "zze", "zzf", n.class, "zzg", w.class});
        }
        if (i2 == 3) {
            return new v();
        }
        f44 f44Var = null;
        if (i2 == 4) {
            return new w54(f44Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zzf.size();
    }

    public final int E() {
        return this.zze.size();
    }

    public final int F() {
        return this.zzg.size();
    }

    public final int G() {
        return this.zzd.size();
    }

    public final List K() {
        return this.zzf;
    }

    public final List L() {
        return this.zze;
    }

    public final List M() {
        return this.zzg;
    }

    public final List N() {
        return this.zzd;
    }
}
