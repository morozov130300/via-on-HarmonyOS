package com.google.android.gms.internal.measurement;

import defpackage.c64;
import defpackage.f44;
import defpackage.rg4;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class x extends g0 implements rg4 {
    private static final x zza;
    private int zzd;
    private long zze;
    private String zzf = "";
    private String zzg = "";
    private long zzh;
    private float zzi;
    private double zzj;

    static {
        x xVar = new x();
        zza = xVar;
        g0.y(x.class, xVar);
    }

    public static c64 G() {
        return (c64) zza.l();
    }

    public static /* synthetic */ void K(x xVar, long j) {
        xVar.zzd |= 1;
        xVar.zze = j;
    }

    public static /* synthetic */ void L(x xVar, String str) {
        str.getClass();
        xVar.zzd |= 2;
        xVar.zzf = str;
    }

    public static /* synthetic */ void M(x xVar, String str) {
        str.getClass();
        xVar.zzd |= 4;
        xVar.zzg = str;
    }

    public static /* synthetic */ void N(x xVar) {
        xVar.zzd &= -5;
        xVar.zzg = zza.zzg;
    }

    public static /* synthetic */ void O(x xVar, long j) {
        xVar.zzd |= 8;
        xVar.zzh = j;
    }

    public static /* synthetic */ void P(x xVar) {
        xVar.zzd &= -9;
        xVar.zzh = 0L;
    }

    public static /* synthetic */ void Q(x xVar, double d) {
        xVar.zzd |= 32;
        xVar.zzj = d;
    }

    public static /* synthetic */ void R(x xVar) {
        xVar.zzd &= -33;
        xVar.zzj = 0.0d;
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new x();
        }
        f44 f44Var = null;
        if (i2 == 4) {
            return new c64(f44Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final double D() {
        return this.zzj;
    }

    public final long E() {
        return this.zzh;
    }

    public final long F() {
        return this.zze;
    }

    public final String I() {
        return this.zzf;
    }

    public final String J() {
        return this.zzg;
    }

    public final boolean S() {
        return (this.zzd & 32) != 0;
    }

    public final boolean T() {
        return (this.zzd & 8) != 0;
    }

    public final boolean U() {
        return (this.zzd & 1) != 0;
    }

    public final boolean V() {
        return (this.zzd & 4) != 0;
    }
}
