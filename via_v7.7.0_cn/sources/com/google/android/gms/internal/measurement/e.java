package com.google.android.gms.internal.measurement;

import defpackage.b24;
import defpackage.rg4;
import defpackage.v24;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class e extends g0 implements rg4 {
    private static final e zza;
    private int zzd;
    private int zze;
    private String zzf = "";
    private c zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        e eVar = new e();
        zza = eVar;
        g0.y(e.class, eVar);
    }

    public static v24 F() {
        return (v24) zza.l();
    }

    public static /* synthetic */ void I(e eVar, String str) {
        eVar.zzd |= 2;
        eVar.zzf = str;
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final Object C(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return g0.v(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new e();
        }
        b24 b24Var = null;
        if (i2 == 4) {
            return new v24(b24Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zze;
    }

    public final c E() {
        c cVar = this.zzg;
        return cVar == null ? c.E() : cVar;
    }

    public final String H() {
        return this.zzf;
    }

    public final boolean J() {
        return this.zzh;
    }

    public final boolean K() {
        return this.zzi;
    }

    public final boolean L() {
        return this.zzj;
    }

    public final boolean M() {
        return (this.zzd & 1) != 0;
    }

    public final boolean N() {
        return (this.zzd & 32) != 0;
    }
}
