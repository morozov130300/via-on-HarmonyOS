package com.google.android.gms.internal.measurement;

import defpackage.f44;
import defpackage.lf4;
import defpackage.rg4;
import defpackage.t44;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class o extends g0 implements rg4 {
    private static final o zza;
    private int zzd;
    private lf4 zze = g0.s();
    private String zzf = "";
    private long zzg;
    private long zzh;
    private int zzi;

    static {
        o oVar = new o();
        zza = oVar;
        g0.y(o.class, oVar);
    }

    public static t44 H() {
        return (t44) zza.l();
    }

    public static /* synthetic */ void M(o oVar, int i, q qVar) {
        qVar.getClass();
        oVar.X();
        oVar.zze.set(i, qVar);
    }

    public static /* synthetic */ void N(o oVar, q qVar) {
        qVar.getClass();
        oVar.X();
        oVar.zze.add(qVar);
    }

    public static /* synthetic */ void O(o oVar, Iterable iterable) {
        oVar.X();
        d0.i(iterable, oVar.zze);
    }

    public static /* synthetic */ void Q(o oVar, int i) {
        oVar.X();
        oVar.zze.remove(i);
    }

    public static /* synthetic */ void R(o oVar, String str) {
        str.getClass();
        oVar.zzd |= 1;
        oVar.zzf = str;
    }

    public static /* synthetic */ void S(o oVar, long j) {
        oVar.zzd |= 2;
        oVar.zzg = j;
    }

    public static /* synthetic */ void T(o oVar, long j) {
        oVar.zzd |= 4;
        oVar.zzh = j;
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zzd", "zze", q.class, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new o();
        }
        f44 f44Var = null;
        if (i2 == 4) {
            return new t44(f44Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zzi;
    }

    public final int E() {
        return this.zze.size();
    }

    public final long F() {
        return this.zzh;
    }

    public final long G() {
        return this.zzg;
    }

    public final q J(int i) {
        return (q) this.zze.get(i);
    }

    public final String K() {
        return this.zzf;
    }

    public final List L() {
        return this.zze;
    }

    public final boolean U() {
        return (this.zzd & 8) != 0;
    }

    public final boolean V() {
        return (this.zzd & 4) != 0;
    }

    public final boolean W() {
        return (this.zzd & 2) != 0;
    }

    public final void X() {
        lf4 lf4Var = this.zze;
        if (lf4Var.b()) {
            return;
        }
        this.zze = g0.t(lf4Var);
    }
}
