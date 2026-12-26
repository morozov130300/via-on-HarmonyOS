package com.google.android.gms.internal.measurement;

import defpackage.f44;
import defpackage.lf4;
import defpackage.rg4;
import defpackage.y44;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class q extends g0 implements rg4 {
    private static final q zza;
    private int zzd;
    private long zzg;
    private float zzh;
    private double zzi;
    private String zze = "";
    private String zzf = "";
    private lf4 zzj = g0.s();

    static {
        q qVar = new q();
        zza = qVar;
        g0.y(q.class, qVar);
    }

    public static y44 H() {
        return (y44) zza.l();
    }

    public static /* synthetic */ void M(q qVar, String str) {
        str.getClass();
        qVar.zzd |= 1;
        qVar.zze = str;
    }

    public static /* synthetic */ void N(q qVar, String str) {
        str.getClass();
        qVar.zzd |= 2;
        qVar.zzf = str;
    }

    public static /* synthetic */ void O(q qVar) {
        qVar.zzd &= -3;
        qVar.zzf = zza.zzf;
    }

    public static /* synthetic */ void P(q qVar, long j) {
        qVar.zzd |= 4;
        qVar.zzg = j;
    }

    public static /* synthetic */ void Q(q qVar) {
        qVar.zzd &= -5;
        qVar.zzg = 0L;
    }

    public static /* synthetic */ void R(q qVar, double d) {
        qVar.zzd |= 16;
        qVar.zzi = d;
    }

    public static /* synthetic */ void S(q qVar) {
        qVar.zzd &= -17;
        qVar.zzi = 0.0d;
    }

    public static /* synthetic */ void T(q qVar, q qVar2) {
        qVar2.getClass();
        qVar.b0();
        qVar.zzj.add(qVar2);
    }

    public static /* synthetic */ void U(q qVar, Iterable iterable) {
        qVar.b0();
        d0.i(iterable, qVar.zzj);
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", q.class});
        }
        if (i2 == 3) {
            return new q();
        }
        f44 f44Var = null;
        if (i2 == 4) {
            return new y44(f44Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final double D() {
        return this.zzi;
    }

    public final float E() {
        return this.zzh;
    }

    public final int F() {
        return this.zzj.size();
    }

    public final long G() {
        return this.zzg;
    }

    public final String J() {
        return this.zze;
    }

    public final String K() {
        return this.zzf;
    }

    public final List L() {
        return this.zzj;
    }

    public final boolean W() {
        return (this.zzd & 16) != 0;
    }

    public final boolean X() {
        return (this.zzd & 8) != 0;
    }

    public final boolean Y() {
        return (this.zzd & 4) != 0;
    }

    public final boolean Z() {
        return (this.zzd & 1) != 0;
    }

    public final boolean a0() {
        return (this.zzd & 2) != 0;
    }

    public final void b0() {
        lf4 lf4Var = this.zzj;
        if (lf4Var.b()) {
            return;
        }
        this.zzj = g0.t(lf4Var);
    }
}
